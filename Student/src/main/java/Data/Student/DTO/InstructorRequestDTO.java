package Data.Student.DTO;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(description = "Request payload for creating or updating an instructor")
public class InstructorRequestDTO {

    @Schema(description = "Full name of the instructor", example = "vasanth")
    @NotBlank(message = "Name is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters")
    private String name;

    @Schema(description = "Email address of the student", example = "vasanth@example.com")
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z._%+-]*@gmail\\.com$",
        message = "Email must start with letter and be gmail only")
    private String email;

    @Schema(description = "Birth date of the instructor", example = "2003-10-28")
    @NotNull(message = "Birth date is required")
    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;

    @Schema(description = "Address of the instructor", example = "123 Main St")
    @NotBlank(message = "Address is required")
    private String address;

    @Schema(description = "City of the instructor", example = "Chennai")
    @NotBlank(message = "City is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "City must contain only letters")
    private String city;

    @Schema(description = "State of the instructor", example = "Tamil Nadu")
    @NotBlank(message = "State is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "State must contain only letters")
    private String state;

    @Schema(description = "Country of the instructor", example = "India")
    @NotBlank(message = "Country is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Country must contain only letters")
    private String country;
}
