package Data.Student.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(description = "Request payload for creating or updating a course")
public class CourseRequestDTO {

    @Schema(description = "Name of the course", example = "Computer Science")
    @NotBlank(message = "Course name is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters")
    private String coursename;

    @Schema(description = "Department offering the course", example = "Engineering")
    @NotBlank(message = "Department is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters")
    private String department;

    @Schema(description = "Duration of the course in years", example = "4")
    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be greater than 0")
    private Integer duration;

    @Schema(description = "Fees of the course", example = "50000")
    private Double fees;
}
