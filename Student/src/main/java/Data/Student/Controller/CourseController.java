package Data.Student.Controller;

import Data.Student.DTO.CourseRequestDTO;
import Data.Student.DTO.CourseResponseDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.CourseService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import Data.Student.Service.CourseBulkService;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    @Autowired
    private CourseService service;

    @Autowired
    private CourseBulkService bulkService;

    // @GetMapping
    // public ResponseEntity<ApiResponse> getAllCourses() {
    //     return ResponseEntity.ok(
    //         new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll()));
    // }
//PAGINATION
    // @GetMapping("/paged")
    // public ResponseEntity<ApiResponse> getCourses(
    //         @RequestParam(required = false) String search,
    //         @RequestParam(defaultValue = "0") int page,
    //         @RequestParam(defaultValue = "5") int size) {
    //     return ResponseEntity.ok(
    //         new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll(search, page, size)));
    // }
    //FILTER
//     @GetMapping("/filter")
// public ResponseEntity<ApiResponse> filterCourses(
//         @RequestParam(required = false) String search,
//         @RequestParam(required = false) String department,
//         @RequestParam(required = false) Boolean active,
//         @RequestParam(defaultValue = "0") int page,
//         @RequestParam(defaultValue = "5") int size) {

//     return ResponseEntity.ok(
//         new ApiResponse(HttpStatus.OK.value(),"FILTER + SEARCH SUCCESS",service.filterCourses(search, department, active, page, size))
//     );
// }

@GetMapping
public ResponseEntity<ApiResponse> getCourses(
        @RequestParam(required = false) String search,
        @RequestParam(required = false) String department,
        @RequestParam(required = false) Boolean active,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
        new ApiResponse(
            HttpStatus.OK.value(),
            "SUCCESS",
            service.getCourses(search, department, active, page, size, sortBy, direction)
        )
    );
}
    @GetMapping("/active")
    public ResponseEntity<ApiResponse> getActiveCourses() {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listActiveCourses()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getCourse(@PathVariable Integer id) {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.get(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createCourse(@Valid @RequestBody CourseRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse(HttpStatus.CREATED.value(), "Course created successfully", service.save(dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateCourse(@PathVariable Integer id, @Valid @RequestBody CourseRequestDTO dto) {
        try {
            return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), "Course updated successfully", service.update(id, dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCourse(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Deleted successfully", null));
    }

    @DeleteMapping("/softdelete/{id}")
    public ResponseEntity<ApiResponse> softDelete(@PathVariable Integer id) {
        service.softDelete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Soft deleted successfully", null));
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<ApiResponse> activate(@PathVariable Integer id) {
        service.activate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Course activated successfully", null));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse> deactivate(@PathVariable Integer id) {
        service.deactivate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Course deactivated successfully", null));
    }

    @PostMapping("/bulk-upload")
    public ResponseEntity<ApiResponse> bulkUpload(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty())
                return ResponseEntity.badRequest().body(new ApiResponse(HttpStatus.BAD_REQUEST.value(), "File is empty", null));
            int count = bulkService.bulkUpload(file);
            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), count + " courses uploaded successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Upload failed: " + e.getMessage(), null));
        }
    }
}
