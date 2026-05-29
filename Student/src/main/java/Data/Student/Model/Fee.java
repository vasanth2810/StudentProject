package Data.Student.Model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Fee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String feeCode;
    private String studentCode;
    private String studentName;
    private String courseName;
    private String batchName;

    private Double totalAmount;
    private Double paidAmount;
    private Double balanceAmount;

    private LocalDate dueDate;
    private LocalDate paidDate;

    private String status = "PENDING";

    private boolean active = true;
    private boolean deleted = false;
}
