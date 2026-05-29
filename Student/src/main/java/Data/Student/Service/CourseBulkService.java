package Data.Student.Service;

import Data.Student.Model.Course;
import Data.Student.Repository.CourseRepo;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseBulkService {

    @Autowired
    private CourseRepo repo;

    public int bulkUpload(MultipartFile file) throws Exception {
        List<Course> courses = new ArrayList<>();
        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Course c = new Course();
                c.setCoursename(getCellValue(row, 0));
                c.setDepartment(getCellValue(row, 1));
                c.setDuration(Integer.parseInt(getCellValue(row, 2)));
                c.setActive(true);
                c.setDeleted(false);
                courses.add(c);
            }
        }
        repo.saveAll(courses);
        return courses.size();
    }

    private String getCellValue(Row row, int col) {
        Cell cell = row.getCell(col);
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            default -> "";
        };
    }
}
