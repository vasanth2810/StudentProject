package Data.Student.Service;

import Data.Student.Model.Batch;
import Data.Student.Repository.BatchRepo;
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
public class BatchBulkService {

    @Autowired
    private BatchRepo repo;

    public int bulkUpload(MultipartFile file) throws Exception {
        List<Batch> batches = new ArrayList<>();
        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Batch b = new Batch();
                b.setBatchName(getCellValue(row, 0));
                b.setStartDate(LocalDate.parse(getCellValue(row, 1)));
                b.setEndDate(LocalDate.parse(getCellValue(row, 2)));
                b.setActive(true);
                b.setDeleted(false);
                batches.add(b);
            }
        }
        repo.saveAll(batches);
        return batches.size();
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
