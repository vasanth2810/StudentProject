package Data.Student.DTO;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@Schema(description = "Request payload for creating or updating a fee")
public class FeeRequestDTO {

    @Schema(description = "Student code", example = "STD0001")
    @NotBlank(message = "Student code is required")
    private String studentCode;

    @Schema(description = "Student name", example = "John Doe")
    @NotBlank(message = "Student name is required")
    private String studentName;

    @Schema(description = "Course name", example = "Computer Science")
    @NotBlank(message = "Course name is required")
    private String courseName;

    @Schema(description = "Batch name", example = "Batch A")
    @NotBlank(message = "Batch name is required")
    private String batchName;

    @Schema(description = "Total fee amount", example = "50000.0")
    @NotNull(message = "Total amount is required")
    @Positive(message = "Total amount must be positive")
    private Double totalAmount;

    @Schema(description = "Amount paid", example = "25000.0")
    @NotNull(message = "Paid amount is required")
    private Double paidAmount;

    @Schema(description = "Due date for fee payment", example = "2026-06-30")
    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @Schema(description = "Date of payment", example = "2026-04-01")
    private LocalDate paidDate;

    @Schema(description = "Payment status", example = "PENDING")
    private String status;
}
