package Data.Student.Payload.Response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {

  private int HttpStatus;
  private String Message;
  private Object Data;

    


}
