package Data.Student.Model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "student_report")
public class StudentReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private int totalRows;
    private int successCount;
    private int failedCount;
    private LocalDateTime uploadedAt;
    private int fees;

    @Column(columnDefinition = "TEXT")
    private String errors; // comma-separated error messages
}
