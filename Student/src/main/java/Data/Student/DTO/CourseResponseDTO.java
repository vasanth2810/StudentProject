package Data.Student.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Response payload for a course")
public class CourseResponseDTO {

    @Schema(description = "Course ID", example = "1")
    private Integer id;

    @Schema(description = "Name of the course", example = "Computer Science")
    private String coursename;

    @Schema(description = "Department offering the course", example = "Engineering")
    private String department;

    @Schema(description = "Duration of the course in years", example = "4")
    private Integer duration;

    @Schema(description = "Fees of the course", example = "50000")
    private Double fees;

    @Schema(description = "Whether the course is active", example = "true")
    private boolean active;

    @Schema(description = "Whether the course is soft deleted", example = "false")
    private boolean deleted;
}
