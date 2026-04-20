package Data.Student.DTO;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema
public class BatchResponseDTO {

    @Schema(description = "Batch ID", example = "1")
    private Long id;

    @Schema(description = "Auto generated batch code", example = "202603001")
    private String batchCode;

    @Schema(description = "Name of the batch", example = "Batch A")
    private String batchName;

    @Schema(description = "Start date of the batch", example = "2026-03-01")
    private LocalDate startDate;

    @Schema(description = "End date of the batch", example = "2026-06-30")
    private LocalDate endDate;

    @Schema(description = "Status of the batch", example = "ACTIVE")
    private String status;

    @Schema(description = "Whether the batch is active", example = "true")
    private boolean active;

    @Schema(description = "Whether the batch is soft deleted", example = "false")
    private boolean deleted;
}
