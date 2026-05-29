package Data.Student.DTO;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Response payload for a fee")
public class FeeResponseDTO {

    @Schema(description = "Fee ID", example = "1")
    private Long id;

    @Schema(description = "Auto-generated fee code", example = "FEE2026040001")
    private String feeCode;

    @Schema(description = "Student code", example = "STD0001")
    private String studentCode;

    @Schema(description = "Student name", example = "John Doe")
    private String studentName;

    @Schema(description = "Course name", example = "Computer Science")
    private String courseName;

    @Schema(description = "Batch name", example = "Batch A")
    private String batchName;

    @Schema(description = "Total fee amount", example = "50000.0")
    private Double totalAmount;

    @Schema(description = "Amount paid", example = "25000.0")
    private Double paidAmount;

    @Schema(description = "Balance amount", example = "25000.0")
    private Double balanceAmount;

    @Schema(description = "Due date", example = "2026-06-30")
    private LocalDate dueDate;

    @Schema(description = "Paid date", example = "2026-04-01")
    private LocalDate paidDate;

    @Schema(description = "Payment status", example = "PENDING")
    private String status;

    @Schema(description = "Whether the fee record is active", example = "true")
    private boolean active;

    @Schema(description = "Whether the fee record is deleted", example = "false")
    private boolean deleted;
}
