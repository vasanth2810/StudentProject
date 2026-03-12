package Data.Student.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
//you use  @data, @data import lombok file ,
//  Lombok import file use to get, set , put , delete . 
// you would type it will give succession.

@Entity
//Entity used with create table with MYSQL
//you use @Entity Table create automaticaly


//@Table is create table name

public class Student {
    

    @Id//@ is used to primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Integer id ;
    private String name ;
    private String email ;
    private String course ;
    private Integer age ;


    private Boolean deleted = false;   // Soft delete column
}

