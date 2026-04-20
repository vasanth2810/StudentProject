package Data.Student.DTO;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;



@Data
@AllArgsConstructor
@Schema(description = "Request payload for creating or updating a batch")
public class BatchRequestDTO {

    @Schema(description = "Name of the batch", example = "Batch A")
    @NotBlank(message = "Batch name is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters")
    private String batchName;

    @Schema(description = "Start date of the batch", example = "2026-03-01")
    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @Schema(description = "End date of the batch", example = "2026-06-30")
    @NotNull(message = "End date is required")
    private LocalDate endDate;

}
    


