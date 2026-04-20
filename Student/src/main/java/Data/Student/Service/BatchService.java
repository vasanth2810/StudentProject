package Data.Student.Service;

import java.util.List;

import org.springframework.data.domain.Page;

import Data.Student.DTO.BatchRequestDTO;
import Data.Student.DTO.BatchResponseDTO;

public interface BatchService {

    List<BatchResponseDTO> listAll();

    //Page<BatchResponseDTO> listAll(String search, int page, int size);

    //Page<BatchResponseDTO> filterBatches(String search, String status, Boolean active, int page, int size);

    Page<BatchResponseDTO> getBatches(
        String search, String status, Boolean active,
        int page, int size, String sortBy, String direction);
        
    List<BatchResponseDTO> listActiveBatches();

    BatchResponseDTO get(Long id);

    BatchResponseDTO save(BatchRequestDTO dto);

    BatchResponseDTO update(Long id, BatchRequestDTO dto);

    void delete(Long id);

    void softDelete(Long id);

    void activate(Long id);

    void deactivate(Long id);
}
