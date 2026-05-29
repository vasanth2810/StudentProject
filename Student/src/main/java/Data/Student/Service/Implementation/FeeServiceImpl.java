package Data.Student.Service.Implementation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import Data.Student.DTO.FeeRequestDTO;
import Data.Student.DTO.FeeResponseDTO;
import Data.Student.Model.Fee;
import Data.Student.Repository.FeeRepo;
import Data.Student.Service.FeeService;

@Service
public class FeeServiceImpl implements FeeService {

    @Autowired
    private FeeRepo repo;

    @Override
    public List<FeeResponseDTO> listAll() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }

    @Override
    public Page<FeeResponseDTO> listAll(String search, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        if (search != null && !search.isEmpty()) {
            return repo.searchAllColumns(search, pageable).map(this::mapToDto);
        }
        return repo.findByDeletedFalse(pageable).map(this::mapToDto);
    }

    @Override
    public FeeResponseDTO get(Long id) {
        return mapToDto(repo.findById(id).orElse(null));
    }

    @Override
    public FeeResponseDTO save(FeeRequestDTO dto) {
        Fee f = new Fee();
        f.setFeeCode(generateFeeCode());
        f.setStudentCode(dto.getStudentCode());
        f.setStudentName(dto.getStudentName());
        f.setCourseName(dto.getCourseName());
        f.setBatchName(dto.getBatchName());
        f.setTotalAmount(dto.getTotalAmount());
        f.setPaidAmount(dto.getPaidAmount());
        f.setBalanceAmount(dto.getTotalAmount() - dto.getPaidAmount());
        f.setDueDate(dto.getDueDate());
        f.setPaidDate(dto.getPaidDate());
        f.setStatus(dto.getStatus() != null ? dto.getStatus() : "PENDING");
        f.setActive(true);
        f.setDeleted(false);
        return mapToDto(repo.save(f));
    }

    @Override
    public FeeResponseDTO update(Long id, FeeRequestDTO dto) {
        Fee f = repo.findById(id).orElseThrow(() -> new RuntimeException("Fee not found"));
        f.setStudentCode(dto.getStudentCode());
        f.setStudentName(dto.getStudentName());
        f.setCourseName(dto.getCourseName());
        f.setBatchName(dto.getBatchName());
        f.setTotalAmount(dto.getTotalAmount());
        f.setPaidAmount(dto.getPaidAmount());
        f.setBalanceAmount(dto.getTotalAmount() - dto.getPaidAmount());
        f.setDueDate(dto.getDueDate());
        f.setPaidDate(dto.getPaidDate());
        if (dto.getStatus() != null) f.setStatus(dto.getStatus());
        return mapToDto(repo.save(f));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public void softDelete(Long id) {
        Fee f = repo.findById(id).orElseThrow(() -> new RuntimeException("Fee not found"));
        f.setDeleted(true);
        f.setActive(false);
        repo.save(f);
    }

    @Override
    public void activate(Long id) {
        Fee f = repo.findById(id).orElseThrow(() -> new RuntimeException("Fee not found"));
        f.setActive(true);
        repo.save(f);
    }

    @Override
    public void deactivate(Long id) {
        Fee f = repo.findById(id).orElseThrow(() -> new RuntimeException("Fee not found"));
        f.setActive(false);
        repo.save(f);
    }

    private String generateFeeCode() {
        String prefix = "FEE" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        long count = repo.count() + 1;
        return prefix + String.format("%04d", count);
    }

    private FeeResponseDTO mapToDto(Fee f) {
        if (f == null) return null;
        FeeResponseDTO dto = new FeeResponseDTO();
        dto.setId(f.getId());
        dto.setFeeCode(f.getFeeCode());
        dto.setStudentCode(f.getStudentCode());
        dto.setStudentName(f.getStudentName());
        dto.setCourseName(f.getCourseName());
        dto.setBatchName(f.getBatchName());
        dto.setTotalAmount(f.getTotalAmount());
        dto.setPaidAmount(f.getPaidAmount());
        dto.setBalanceAmount(f.getBalanceAmount());
        dto.setDueDate(f.getDueDate());
        dto.setPaidDate(f.getPaidDate());
        dto.setStatus(f.getStatus());
        dto.setActive(f.isActive());
        dto.setDeleted(f.isDeleted());
        return dto;
    }
}
