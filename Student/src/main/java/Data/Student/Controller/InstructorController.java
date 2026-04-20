package Data.Student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Data.Student.DTO.InstructorRequestDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.InstructorService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/instructor")
public class InstructorController {

    @Autowired
    private InstructorService service;

    // @GetMapping
    // public ResponseEntity<ApiResponse> getAll() {
    //     return ResponseEntity.ok(
    //         new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll()));
    // }

    // @GetMapping("/paged")
    // public ResponseEntity<ApiResponse> getPaged(
    //         @RequestParam(required = false) String search,
    //         @RequestParam(defaultValue = "0") int page,
    //         @RequestParam(defaultValue = "10") int size) {
    //     return ResponseEntity.ok(
    //         new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll(search, page, size)));
    // }
//FILTER
// @GetMapping("/filter")
// public ResponseEntity<ApiResponse> filterInstructors(
//         @RequestParam(required = false) String search,
//         @RequestParam(required = false) String city,
//         @RequestParam(required = false) String state,
//         @RequestParam(required = false) Boolean active,
//         @RequestParam(defaultValue = "0") int page,
//         @RequestParam(defaultValue = "10") int size) {

//     return ResponseEntity.ok(
//         new ApiResponse(HttpStatus.OK.value(),"FILTER + SEARCH SUCCESS",service.filterInstructors(search, city, state, active, page, size))
//     );
// }

@GetMapping
public ResponseEntity<ApiResponse> getInstructors(
        @RequestParam(required = false) String search,
        @RequestParam(required = false) String city,
        @RequestParam(required = false) String state,
        @RequestParam(required = false) Boolean active,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
        new ApiResponse(
            HttpStatus.OK.value(),
            "SUCCESS",
            service.getInstructors(search, city, state, active, page, size, sortBy, direction)
        )
    );
}

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.get(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody InstructorRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse(HttpStatus.CREATED.value(), "Instructor created successfully", service.save(dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable Integer id, @Valid @RequestBody InstructorRequestDTO dto) {
        try {
            return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), "Instructor updated successfully", service.update(id, dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "Deleted successfully", null));
    }

    @DeleteMapping("/softdelete/{id}")
    public ResponseEntity<ApiResponse> softDelete(@PathVariable Integer id) {
        service.softDelete(id);
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "Soft deleted successfully", null));
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<ApiResponse> activate(@PathVariable Integer id) {
        service.activate(id);
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "Instructor activated successfully", null));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse> deactivate(@PathVariable Integer id) {
        service.deactivate(id);
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "Instructor deactivated successfully", null));
    }
}
