package Data.Student.Model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String coursename;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private Integer duration;

    private Double fees;

    //IS ACTIVE

    @Column(nullable = false)
    private boolean active = true;

    //IS DELETE//soft delete

    @Column(nullable = false)
    private boolean deleted = false;








}
