package Data.Student.Model;

import java.time.LocalDate;
import java.time.Period;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Data
@Entity
@SQLDelete(sql = "UPDATE student SET deleted = true WHERE id=?")
@SQLRestriction("deleted = false")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String studentCode;

    private String name;
    private String email;
    

    
    private LocalDate birthDate;

    @Column(nullable = false) //Age (stored in DB, auto calculated from birthDate)
    private Integer age;

    //Auto Calculate Age Before Save and Update
    @PrePersist //runs before INSERT
    @PreUpdate // runs before UPDATE
    public void calculateAge(){
        if(birthDate != null){
            this.age = Period.between(birthDate, LocalDate.now()).getYears();
        }
    }
    //Location Fields
    private String address;
    private String city;
    private String state;
    private String country;
    private Integer pincode;

    //Is Active
    @Column(nullable = false)
    private boolean active = true;

    //Is Delete
    @Column(nullable = false)
    private boolean deleted = false;

    //Soft Delete
   // @Column(nullable = false)
    //private boolean deleted = false;
}

