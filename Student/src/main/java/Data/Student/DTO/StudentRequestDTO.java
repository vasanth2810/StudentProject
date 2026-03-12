package Data.Student.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Data

public class StudentRequestDTO {

    //private Integer id;

    @NotBlank(message = "Name is mandatory")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Course is required")
    private String course;

    @Min(value = 19, message = "Age must be greater than or equal to 19")
    @Max(value = 70, message = "Age must be less than or equal to 70")
    private Integer age;

}
