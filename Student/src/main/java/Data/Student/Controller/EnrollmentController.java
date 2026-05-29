package Data.Student.Controller;

import Data.Student.DTO.EnrollmentRequestDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping
    public ResponseEntity<ApiResponse> enroll(@RequestBody EnrollmentRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse(HttpStatus.CREATED.value(), "Enrolled successfully", enrollmentService.enroll(dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", enrollmentService.getAll()));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse> getByStudent(@PathVariable Integer studentId) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", enrollmentService.getByStudent(studentId)));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<ApiResponse> getByCourse(@PathVariable Integer courseId) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", enrollmentService.getByCourse(courseId)));
    }

    @GetMapping("/batch/{batchId}")
    public ResponseEntity<ApiResponse> getByBatch(@PathVariable Long batchId) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", enrollmentService.getByBatch(batchId)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Enrollment deleted", null));
    }
}
