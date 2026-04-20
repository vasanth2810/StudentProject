package Data.Student.Model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private String batchName;
    private String batchCode;

    private LocalDate startDate;
    private LocalDate endDate;

    private String status = "ACTIVE";

    private boolean deleted = false;
    private boolean active = true;
}