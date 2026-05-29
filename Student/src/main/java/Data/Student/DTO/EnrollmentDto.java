package Data.Student.DTO;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EnrollmentDto {

    private Long id;

    // Student
    private Integer studentId;
    private String studentCode;
    private String studentName;
    private String studentEmail;

    // Course
    private Integer courseId;
    private String courseName;
    private String department;
    private Double fees;

    // Batch
    private Long batchId;
    private String batchCode;
    private String batchName;
    private java.time.LocalDate startDate;
    private java.time.LocalDate endDate;

    private Integer duration;

    private LocalDate enrolledDate;
    private String status;
}
