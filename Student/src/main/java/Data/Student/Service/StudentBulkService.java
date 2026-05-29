package Data.Student.Service;

import Data.Student.Model.Student;
import Data.Student.Repository.StudentRepo;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentBulkService {

    @Autowired
    private StudentRepo repo;

    public int bulkUpload(MultipartFile file) throws Exception {
        List<Student> students = new ArrayList<>();
        try (InputStream is = file.getInputStream();
            Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Student s = new Student();
                s.setName(getCellValue(row, 0));
                s.setEmail(getCellValue(row, 1));
                s.setBirthDate(LocalDate.parse(getCellValue(row, 2)));
                s.setAddress(getCellValue(row, 3));
                s.setCity(getCellValue(row, 4));
                s.setState(getCellValue(row, 5));
                s.setCountry(getCellValue(row, 6));
                s.setPincode(Integer.parseInt(getCellValue(row, 7)));
                s.setActive(true);
                s.setDeleted(false);
                students.add(s);
            }
        }
        repo.saveAll(students);
        return students.size();
    }

    private String getCellValue(Row row, int col) {
        Cell cell = row.getCell(col);
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> DateUtil.isCellDateFormatted(cell)
                    ? cell.getLocalDateTimeCellValue().toLocalDate().toString()
                    : String.valueOf((long) cell.getNumericCellValue());
            default -> "";
        };
    }
}
