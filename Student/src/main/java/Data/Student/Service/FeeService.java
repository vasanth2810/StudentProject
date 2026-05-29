package Data.Student.Service;

import java.util.List;

import org.springframework.data.domain.Page;

import Data.Student.DTO.FeeRequestDTO;
import Data.Student.DTO.FeeResponseDTO;

public interface FeeService {

    List<FeeResponseDTO> listAll();

    Page<FeeResponseDTO> listAll(String search, int page, int size);

    FeeResponseDTO get(Long id);

    FeeResponseDTO save(FeeRequestDTO dto);

    FeeResponseDTO update(Long id, FeeRequestDTO dto);

    void delete(Long id);

    void softDelete(Long id);

    void activate(Long id);

    void deactivate(Long id);
}
