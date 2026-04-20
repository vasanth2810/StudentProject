package Data.Student.DTO;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Response payload for an instructor")
public class InstructorResponseDTO {

    @Schema(description = "Instructor ID", example = "1")
    private Integer id;

    @Schema(description = "Auto-generated instructor code", example = "INS0001")
    private String instructorCode;

    @Schema(description = "Full name of the instructor", example = "John Smith")
    private String name;

    @Schema(description = "Email of the instructor", example = "john@example.com")
    private String email;

    @Schema(description = "Birth date of the instructor", example = "1990-05-15")
    private LocalDate birthDate;

    @Schema(description = "Age of the instructor", example = "35")
    private Integer age;

    @Schema(description = "Address of the instructor", example = "123 Main St")
    private String address;

    @Schema(description = "City of the instructor", example = "Chennai")
    private String city;

    @Schema(description = "State of the instructor", example = "Tamil Nadu")
    private String state;

    @Schema(description = "Country of the instructor", example = "India")
    private String country;

    @Schema(description = "Whether the instructor is active", example = "true")
    private boolean active;

    @Schema(description = "Whether the instructor is soft deleted", example = "false")
    private boolean deleted;
}
