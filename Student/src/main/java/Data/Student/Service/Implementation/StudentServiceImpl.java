package Data.Student.Service.Implementation;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import Data.Student.DTO.StudentDto;
import Data.Student.DTO.StudentReportDto;
import Data.Student.DTO.StudentRequestDTO;
import Data.Student.Model.Student;
import Data.Student.Model.StudentReport;
import Data.Student.Repository.StudentRepo;
import Data.Student.Repository.StudentReportRepo;
import Data.Student.Service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo repo;

    @Autowired
    private StudentReportRepo reportRepo;

    @Override
    public List<StudentDto> listAll() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }

    @Override
    public Page<StudentDto> getStudents(
            String search, String city, String state, Boolean active,
            int page, int size, String sortBy, String direction) {

        search = (search == null || search.isBlank()) ? null : search;
        city   = (city   == null || city.isBlank())   ? null : city;
        state  = (state  == null || state.isBlank())  ? null : state;

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return repo.filterAndSearch(search, city, state, active, pageable).map(this::mapToDto);
    }

    @Override
    public StudentDto save(StudentRequestDTO dto) {
        if (repo.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email already exists: " + dto.getEmail());
        Student s = buildStudent(dto);
        s.setStudentCode(generateStudentCode());
        s.setActive(true);
        s.setDeleted(false);
        return mapToDto(repo.save(s));
    }

    @Override
    public StudentDto update(Integer id, StudentRequestDTO dto) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student Not Found"));
        applyDto(s, dto);
        return mapToDto(repo.save(s));
    }

    @Override
    public StudentDto get(Integer id) {
        return mapToDto(repo.findById(id).orElse(null));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public void softDelete(Integer id) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setDeleted(true);
        s.setActive(false);
        repo.save(s);
    }

    @Override
    public List<StudentDto> findDeletedByFalse() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }

    @Override
    public void activate(Integer id) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setActive(true);
        repo.save(s);
    }

    @Override
    public void deactivate(Integer id) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setActive(false);
        repo.save(s);
    }

    // ─── Bulk Upload ────────────────────────────────────────────────────────────

    @Override
    public StudentReportDto bulkUpload(MultipartFile file) {
        int success = 0, failed = 0, total = 0, totalFees = 0;
        List<String> errors = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            if (rows.hasNext()) rows.next(); // skip header row

            while (rows.hasNext()) {
                Row row = rows.next();
                total++;
                try {
                    String name     = getCellString(row, 0);
                    String email    = getCellString(row, 1);
                    String birthStr = getCellString(row, 2);
                    String address  = getCellString(row, 3);
                    String city     = getCellString(row, 4);
                    String state    = getCellString(row, 5);
                    String country  = getCellString(row, 6);
                    String pinStr   = getCellString(row, 7);
                    String feesStr  = getCellString(row, 8);

                    if (name.isBlank() || email.isBlank() || birthStr.isBlank())
                        throw new RuntimeException("Row " + (row.getRowNum() + 1) + ": name, email, birthDate are required");

                    if (repo.existsByEmail(email))
                        throw new RuntimeException("Row " + (row.getRowNum() + 1) + ": email already exists - " + email);

                    LocalDate birthDate = LocalDate.parse(birthStr);

                    Student s = new Student();
                    s.setStudentCode(generateStudentCode());
                    s.setName(name);
                    s.setEmail(email);
                    s.setBirthDate(birthDate);
                    s.setAddress(address);
                    s.setCity(city);
                    s.setState(state);
                    s.setCountry(country);
                    s.setPincode(pinStr.isBlank() ? null : Integer.parseInt(pinStr));
                    s.setActive(true);
                    s.setDeleted(false);
                    repo.save(s);
                    success++;
                    totalFees += feesStr.isBlank() ? 0 : Integer.parseInt(feesStr);
                } catch (DateTimeParseException e) {
                    failed++;
                    errors.add("Row " + (row.getRowNum() + 1) + ": invalid date format (use yyyy-MM-dd)");
                } catch (Exception e) {
                    failed++;
                    errors.add(e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + e.getMessage());
        }

        StudentReport report = new StudentReport();
        report.setFileName(file.getOriginalFilename());
        report.setTotalRows(total);
        report.setSuccessCount(success);
        report.setFailedCount(failed);
        report.setUploadedAt(LocalDateTime.now());
        report.setFees(totalFees);
        report.setErrors(errors.isEmpty() ? null : String.join(" | ", errors));
        reportRepo.save(report);

        return mapToReportDto(report);
    }

    // ─── Export to Excel ────────────────────────────────────────────────────────

    @Override
    public byte[] exportToExcel() {
        List<Student> students = repo.findByDeletedFalse();
        String[] headers = {"ID", "Student Code", "Name", "Email", "Birth Date", "Age",
                            "Address", "City", "State", "Country", "Pincode", "Active"};

        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Students");

            // header style
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIdx = 1;
            for (Student s : students) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(s.getId());
                row.createCell(1).setCellValue(s.getStudentCode());
                row.createCell(2).setCellValue(s.getName());
                row.createCell(3).setCellValue(s.getEmail());
                row.createCell(4).setCellValue(s.getBirthDate() != null ? s.getBirthDate().toString() : "");
                row.createCell(5).setCellValue(s.getAge() != null ? s.getAge() : 0);
                row.createCell(6).setCellValue(s.getAddress());
                row.createCell(7).setCellValue(s.getCity());
                row.createCell(8).setCellValue(s.getState());
                row.createCell(9).setCellValue(s.getCountry());
                row.createCell(10).setCellValue(s.getPincode() != null ? s.getPincode() : 0);
                row.createCell(11).setCellValue(s.isActive() ? "Yes" : "No");
            }

            for (int i = 0; i < headers.length; i++) sheet.autoSizeColumn(i);

            workbook.write(out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate Excel: " + e.getMessage());
        }
    }

    // ─── Reports ────────────────────────────────────────────────────────────────

    @Override
    public List<StudentReportDto> getReports() {
        return reportRepo.findAll(Sort.by(Sort.Direction.DESC, "uploadedAt"))
                .stream().map(this::mapToReportDto).toList();
    }

    // ─── Helpers ────────────────────────────────────────────────────────────────

    private Student buildStudent(StudentRequestDTO dto) {
        Student s = new Student();
        applyDto(s, dto);
        return s;
    }

    private void applyDto(Student s, StudentRequestDTO dto) {
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setBirthDate(dto.getBirthDate());
        s.setAddress(dto.getAddress());
        s.setCity(dto.getCity());
        s.setState(dto.getState());
        s.setCountry(dto.getCountry());
        s.setPincode(dto.getPincode());
    }

    private String generateStudentCode() {
        Student last = repo.findTopByOrderByIdDesc().orElse(null);
        String lastCode = (last != null) ? last.getStudentCode() : "STD0000";
        int lastNumber = 0;
        try {
            lastNumber = Integer.parseInt(lastCode.replaceAll("\\D", ""));
        } catch (NumberFormatException ignored) {}
        return "STD" + String.format("%04d", lastNumber + 1);
    }

    private String getCellString(Row row, int col) {
        Cell cell = row.getCell(col, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING  -> cell.getStringCellValue().trim();
            case NUMERIC -> DateUtil.isCellDateFormatted(cell)
                    ? cell.getLocalDateTimeCellValue().toLocalDate().toString()
                    : String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default      -> "";
        };
    }

    private StudentDto mapToDto(Student s) {
        if (s == null) return null;
        StudentDto dto = new StudentDto();
        dto.setId(s.getId());
        dto.setStudentCode(s.getStudentCode());
        dto.setName(s.getName());
        dto.setEmail(s.getEmail());
        dto.setBirthDate(s.getBirthDate());
        dto.setAge(s.getAge());
        dto.setAddress(s.getAddress());
        dto.setCity(s.getCity());
        dto.setState(s.getState());
        dto.setCountry(s.getCountry());
        dto.setPincode(s.getPincode());
        dto.setActive(s.isActive());
        dto.setDeleted(s.isDeleted());
        return dto;
    }

    private StudentReportDto mapToReportDto(StudentReport r) {
        StudentReportDto dto = new StudentReportDto();
        dto.setId(r.getId());
        dto.setFileName(r.getFileName());
        dto.setTotalRows(r.getTotalRows());
        dto.setSuccessCount(r.getSuccessCount());
        dto.setFailedCount(r.getFailedCount());
        dto.setUploadedAt(r.getUploadedAt());
        dto.setFees(r.getFees());
        dto.setErrors(r.getErrors());
        return dto;
    }
}
