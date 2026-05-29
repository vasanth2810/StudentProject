package Data.Student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import Data.Student.DTO.StudentDto;
import Data.Student.DTO.StudentRequestDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.StudentService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/Student")
public class StudentController {

    @Autowired
    private StudentService service;

    // @GetMapping
    // public ResponseEntity<ApiResponse> findAll() {
    //     return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll()));
    // }

//     @GetMapping("/paged")
// public ResponseEntity<ApiResponse> getStudents(
//         @RequestParam(required = false) String search,
//         @RequestParam(defaultValue = "0") int page,
//         @RequestParam(defaultValue = "5") int size) {

//     return ResponseEntity.ok(
//         new ApiResponse(
//             HttpStatus.OK.value(),
//             "SUCCESS",
//             service.listAll(search, page, size)
//         )
//     );
// }
//FILTER
// @GetMapping("/filter")
// public ResponseEntity<ApiResponse> filterStudents(
//         @RequestParam(required = false) String search,
//         @RequestParam(required = false) String city,
//         @RequestParam(required = false) String state,
//         @RequestParam(required = false) Boolean active,
//         @RequestParam(defaultValue = "0") int page,
//         @RequestParam(defaultValue = "5") int size) {

//     return ResponseEntity.ok(
//         new ApiResponse(
//             HttpStatus.OK.value(),
//             "FILTER + SEARCH SUCCESS",
//             service.filterStudents(search, city, state, active, page, size)
//         )
//     );
// }

@GetMapping
public ResponseEntity<ApiResponse> getStudents(
        @RequestParam(required = false) String search,
        @RequestParam(required = false) String city,
        @RequestParam(required = false) String state,
        @RequestParam(required = false) Boolean active,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
        new ApiResponse(
            HttpStatus.OK.value(),
            "SUCCESS",
            service.getStudents(search, city, state, active, page, size, sortBy, direction)
        )
    );
}


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getStudent(@PathVariable Integer id) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.get(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> addStudent(@Valid @RequestBody StudentRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse(HttpStatus.CREATED.value(), "Student created successfully", service.save(dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateStudent(@PathVariable Integer id, @Valid @RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStudent(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Deleted Successfully", null));
    }

    @DeleteMapping("/softdelete/{id}")
    public ResponseEntity<ApiResponse> softDelete(@PathVariable Integer id) {
        service.softDelete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Soft Deleted Successfully", null));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse> getActiveStudents() {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.findDeletedByFalse()));
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<ApiResponse> activate(@PathVariable Integer id) {
        service.activate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Student activated successfully", null));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse> deactivate(@PathVariable Integer id) {
        service.deactivate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Student deactivated successfully", null));
    }

    @PostMapping("/bulk-upload")
    public ResponseEntity<ApiResponse> bulkUpload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty())
            return ResponseEntity.badRequest().body(new ApiResponse(HttpStatus.BAD_REQUEST.value(), "File is empty", null));
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Bulk upload completed", service.bulkUpload(file)));
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportToExcel() {
        byte[] data = service.exportToExcel();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=students.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }

    @GetMapping("/reports")
    public ResponseEntity<ApiResponse> getReports() {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.getReports()));
    }
}
