package Data.Student.DTO;

import lombok.Data;

@Data
public class EnrollmentRequestDTO {
    private Integer studentId;
    private Integer courseId;
    private Long batchId;
    private String status;
}
