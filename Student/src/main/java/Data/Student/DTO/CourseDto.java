package Data.Student.DTO;
import lombok.Data;
@Data
public class CourseDto {
    
    private Integer id;
    private String coursename;
    private String department;
    private Integer duration;
    private boolean active;
    private boolean delete;
}
