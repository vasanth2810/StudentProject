package Data.Student.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import Data.Student.DTO.StudentRequestDTO;
import Data.Student.Model.Student;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Repository.StudentRepo;
import Data.Student.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/Student") //Request Mapping is used to connect GET, POST, DELETE , PUT
@RequiredArgsConstructor //It automatically creates a constructor for required fields.//Normally in Spring Boot we inject dependencies (like Service or Repository).

//Controller receives the request and calls the service layer.

public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping
    public  ResponseEntity<ApiResponse> findAll() {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(),"SUCCESS",service.listAll()));
    }
    //GET - MEANS SEE ALL THE DATA
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getStudent(@PathVariable Integer id) {
        return  ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(),"SUCCESS",service.get(id)));
    }
    //POST - MEANS ADD NEW DATA
    @PostMapping
    public ResponseEntity<ApiResponse> addStudent(@Valid @RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(
            new ApiResponse
            (HttpStatus.OK.value(),"SUCCESS",service.save(dto))); 
    }
    //PUT - MEANS UPDATE THE DATA
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateStudent(@Valid @PathVariable Integer id,@RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(),"SUCCESS",service.update(id, dto)));
    }
    // HARD  DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity <ApiResponse> deleteStudent(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(
        new ApiResponse(HttpStatus.OK.value(), "Deleted Successfully",null) );
    }
    
    // SOFT DELETE
    @DeleteMapping("/softdelete/{id}")
    public ResponseEntity<ApiResponse> softDelete(@PathVariable Integer id) {
        service.softDelete(id);
        return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), "Soft Deleted Successfully", null));
    }

    @GetMapping("/Student")
    public ResponseEntity<List<ApiResponse>> getStudent(){
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(),"Succesfully get After deleted",service.findDeletedByFalse()));
        
    }
}