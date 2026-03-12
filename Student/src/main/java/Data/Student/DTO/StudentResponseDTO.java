package Data.Student.DTO;

import lombok.Data;

@Data

public class StudentResponseDTO {
    
    private Integer id;
    private String name;
    private String email;
    private String course;
    private Integer age;

    // public void setid(Long id ){
    //     throw new UnsupportedOperationException("Not supported yet");
    // }

    // public void  setname(String name){
    //     throw new UnsupportedOperationException("Not supported yet");
    // }

    // public void setemail(Email email){
    //     throw new UnsupportedOperationException("Not supported yet");
    // }

    // public void setcourse(String course){
    //     throw new UnsupportedOperationException("Not supported yet");
    // }

    // public void steage(byte age){
    //     throw new UnsupportedOperationException("Not supported yet");
    // }

}
