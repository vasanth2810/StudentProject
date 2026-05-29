package Data.Student.DTO;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class StudentReportDto {
    private Long id;
    private String fileName;
    private int totalRows;
    private int successCount;
    private int failedCount;
    private LocalDateTime uploadedAt;
    private int fees;
    private String errors;
}
