package Data.Student.Controller;

import Data.Student.DTO.BatchRequestDTO;
import Data.Student.Payload.Response.ApiResponse;
import Data.Student.Service.BatchService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Data.Student.Service.BatchBulkService;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/batch")
public class BatchController {

    @Autowired
    private BatchService service;

    @Autowired
    private BatchBulkService bulkService;

    // @GetMapping
    // public ResponseEntity<ApiResponse> getAllBatches() {
    //     return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll()));
    // }

    // @GetMapping("/paged")
    // public ResponseEntity<ApiResponse> getAllBatchesPaged(
    //         @RequestParam(required = false) String search,
    //         @RequestParam(defaultValue = "0") int page,
    //         @RequestParam(defaultValue = "10") int size) {
    //     return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listAll(search, page, size)));
    // }
//FILTER
// @GetMapping("/filter")
// public ResponseEntity<ApiResponse> filterBatches(
//         @RequestParam(required = false) String search,
//         @RequestParam(required = false) String status,
//         @RequestParam(required = false) Boolean active,
//         @RequestParam(defaultValue = "0") int page,
//         @RequestParam(defaultValue = "10") int size) {

//     return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(),"FILTER + SEARCH SUCCESS",service.filterBatches(search, status, active, page, size)));
// }

@GetMapping
public ResponseEntity<ApiResponse> getBatches(
        @RequestParam(required = false) String search,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) Boolean active,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
        new ApiResponse(
            HttpStatus.OK.value(),
            "SUCCESS",
            service.getBatches(search, status, active, page, size, sortBy, direction)
        )
    );
}


    @GetMapping("/active")
    public ResponseEntity<ApiResponse> getActiveBatches() {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.listActiveBatches()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getBatch(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "SUCCESS", service.get(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createBatch(@Valid @RequestBody BatchRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse(HttpStatus.CREATED.value(), "Batch created successfully", service.save(dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateBatch(@PathVariable Long id, @Valid @RequestBody BatchRequestDTO dto) {
        try {
            return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), "Batch updated successfully", service.update(id, dto)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBatch(@PathVariable Long id) {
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
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Batch activated successfully", null));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse> deactivate(@PathVariable Long id) {
        service.deactivate(id);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Batch deactivated successfully", null));
    }

    @PostMapping("/bulk-upload")
    public ResponseEntity<ApiResponse> bulkUpload(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty())
                return ResponseEntity.badRequest().body(new ApiResponse(HttpStatus.BAD_REQUEST.value(), "File is empty", null));
            int count = bulkService.bulkUpload(file);
            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), count + " batches uploaded successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Upload failed: " + e.getMessage(), null));
        }
    }
}
