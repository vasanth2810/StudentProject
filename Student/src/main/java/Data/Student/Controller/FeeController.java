package Data.Student.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Data.Student.DTO.FeeRequestDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.FeeService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/fees")
public class FeeController {

    @Autowired
    private FeeService service;

    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll()));
    }

    @GetMapping("/paged")
    public ResponseEntity<ApiResponse> getPaged(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll(search, page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.get(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody FeeRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse(HttpStatus.CREATED.value(), "Fee created successfully", service.save(dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable Long id, @Valid @RequestBody FeeRequestDTO dto) {
        try {
            return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), "Fee updated successfully", service.update(id, dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Deleted successfully", null));
    }

    @DeleteMapping("/softdelete/{id}")
    public ResponseEntity<ApiResponse> softDelete(@PathVariable Long id) {
        service.softDelete(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Soft deleted successfully", null));
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<ApiResponse> activate(@PathVariable Long id) {
        service.activate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Fee activated successfully", null));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse> deactivate(@PathVariable Long id) {
        service.deactivate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Fee deactivated successfully", null));
    }
}
