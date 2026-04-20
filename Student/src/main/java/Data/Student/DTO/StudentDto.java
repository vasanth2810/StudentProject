package Data.Student.DTO;

import java.time.LocalDate;
import lombok.Data;

@Data
public class StudentDto {
    private Integer id;
    private String studentCode;
    private String name;
    private String email;
    private LocalDate birthDate;
    private Integer age;
    private String address;
    private String city;
    private String state;
    private String country;
    private Integer pincode;
    private boolean active;
    private boolean deleted;
}
