package Data.Student.Service.Implementation;

import Data.Student.DTO.BatchRequestDTO;
import Data.Student.DTO.BatchResponseDTO;
import Data.Student.Model.Batch;
import Data.Student.Repository.BatchRepo;
import Data.Student.Service.BatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class BatchServiceImpl implements BatchService {

    @Autowired
    private BatchRepo repo;

    @Override
    public List<BatchResponseDTO> listAll() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }

    // @Override
    // public Page<BatchResponseDTO> listAll(String search, int page, int size) {
    //     PageRequest pageable = PageRequest.of(page, size);
    //     if (search != null && !search.isEmpty()) {
    //         return repo.searchAllColumns(search, pageable).map(this::mapToDto);
    //     }
    //     return repo.findByDeletedFalse(pageable).map(this::mapToDto);
    // }
//FILTER
// @Override
// public Page<BatchResponseDTO> filterBatches(String search, String status, Boolean active, int page, int size) {

//     PageRequest pageable = PageRequest.of(page, size);

//     //handle empty values
//     search = (search == null || search.isBlank()) ? null : search;
//     status = (status == null || status.isBlank()) ? null : status;

//     return repo.filterAndSearch(search, status, active, pageable)
//             .map(this::mapToDto);
// }

@Override
public Page<BatchResponseDTO> getBatches(
        String search, String status, Boolean active,
        int page, int size, String sortBy, String direction) {

    //handle empty
    search = (search == null || search.isBlank()) ? null : search;
    status = (status == null || status.isBlank()) ? null : status;

    //sorting logic
    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.filterAndSearch(search, status, active, pageable)
            .map(this::mapToDto);
}

    @Override
    public List<BatchResponseDTO> listActiveBatches() {
        return repo.findByActiveTrueAndDeletedFalse().stream().map(this::mapToDto).toList();
    }

    @Override
    public BatchResponseDTO get(Long id) {
        return mapToDto(repo.findById(id).orElse(null));
    }

    @Override
    public BatchResponseDTO save(BatchRequestDTO dto) {
        if (repo.existsByBatchName(dto.getBatchName())) {
            throw new RuntimeException("Batch already exists: " + dto.getBatchName());
        }
        Batch b = new Batch();
        b.setBatchName(dto.getBatchName());
        b.setBatchCode(generateBatchCode());
        b.setStartDate(dto.getStartDate());
        b.setEndDate(dto.getEndDate());
        b.setStatus("ACTIVE");
        b.setActive(true);
        b.setDeleted(false);
        return mapToDto(repo.save(b));
    }

    @Override
    public BatchResponseDTO update(Long id, BatchRequestDTO dto) {
        Batch b = repo.findById(id).orElseThrow(() -> new RuntimeException("Batch not found with id: " + id));
        b.setBatchName(dto.getBatchName());
        b.setStartDate(dto.getStartDate());
        b.setEndDate(dto.getEndDate());
        return mapToDto(repo.save(b));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public void softDelete(Long id) {
        Batch b = repo.findById(id).orElseThrow(() -> new RuntimeException("Batch not found with id: " + id));
        b.setDeleted(true);
        b.setActive(false);
        repo.save(b);
    }

    @Override
    public void activate(Long id) {
        Batch b = repo.findById(id).orElseThrow(() -> new RuntimeException("Batch not found with id: " + id));
        b.setActive(true);
        repo.save(b);
    }

    @Override
    public void deactivate(Long id) {
        Batch b = repo.findById(id).orElseThrow(() -> new RuntimeException("Batch not found with id: " + id));
        b.setActive(false);
        repo.save(b);
    }

    private String generateBatchCode() {
        String prefix = "BAT" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        Batch lastBatch = repo.findTopByBatchCodeStartingWithOrderByBatchCodeDesc(prefix);
        int nextNumber = 1;
        if (lastBatch != null && lastBatch.getBatchCode() != null) {
            String numberPart = lastBatch.getBatchCode().substring(prefix.length());
            try {
                nextNumber = Integer.parseInt(numberPart) + 1;
            } catch (NumberFormatException e) {
                nextNumber = 1;
            }
        }
        return prefix + String.format("%04d", nextNumber);
    }

    private BatchResponseDTO mapToDto(Batch b) {
        if (b == null) return null;
        BatchResponseDTO dto = new BatchResponseDTO();
        dto.setId(b.getId());
        dto.setBatchName(b.getBatchName());
        dto.setBatchCode(b.getBatchCode());
        dto.setStartDate(b.getStartDate());
        dto.setEndDate(b.getEndDate());
        dto.setStatus(b.getStatus());
        dto.setActive(b.isActive());
        dto.setDeleted(b.isDeleted());
        return dto;
    }
}
