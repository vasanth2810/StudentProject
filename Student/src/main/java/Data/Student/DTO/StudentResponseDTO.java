package Data.Student.DTO;

import java.time.LocalDate;

import lombok.Data;

@Data

public class StudentResponseDTO {
    
    private Integer id;
    private String studentCode;
    private String name;
    private String email;
    private LocalDate birthDate;
    private Integer age;
    private String address;
    private String city;
    private String state;
    private String country;
    private Integer pincode;
    private boolean active;
    private boolean deleted;


    
    //private String course;
    //private Integer age;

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
