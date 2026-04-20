package Data.Student.Controller;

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

import Data.Student.DTO.UserRequestDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    // GET /api/users
    @GetMapping
    public ResponseEntity<ApiResponse> getAllUsers() {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll()));
    }

    // GET /api/users/active
    @GetMapping("/active")
    public ResponseEntity<ApiResponse> getActiveUsers() {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listActiveUsers()));
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.get(id)));
    }

    // POST /api/users
    @PostMapping
    public ResponseEntity<ApiResponse> createUser(@Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
            new ApiResponse(HttpStatus.CREATED.value(), "User created successfully", service.save(dto)));
    }

    // PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateUser(
            @PathVariable Integer id,
            @Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "User updated successfully", service.update(id, dto)));
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "User deleted successfully", null));
    }

    // DELETE /api/users/softdelete/{id}
    @DeleteMapping("/softdelete/{id}")
    public ResponseEntity<ApiResponse> softDeleteUser(@PathVariable Integer id) {
        service.softDelete(id);
        return ResponseEntity.ok(
            new ApiResponse(HttpStatus.OK.value(), "User soft deleted successfully", null));
    }
}