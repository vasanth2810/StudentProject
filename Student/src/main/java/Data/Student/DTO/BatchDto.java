package Data.Student.DTO;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BatchDto {
    private Integer Id;
    private String batchcode;
    private String batchname;
    private LocalDate startdate;
    private LocalDate enddate;
    private String Status;


}
