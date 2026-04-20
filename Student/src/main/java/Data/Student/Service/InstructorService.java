package Data.Student.Service;

import Data.Student.DTO.InstructorRequestDTO;
import Data.Student.DTO.InstructorResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InstructorService {

    List<InstructorResponseDTO> listAll();

   // Page<InstructorResponseDTO> listAll(String search, int page, int size);
//FILTER
    //Page<InstructorResponseDTO> filterInstructors(
      //  String search, String city, String state, Boolean active, int page, int size);

    Page<InstructorResponseDTO> getInstructors(
        String search, String city, String state, Boolean active,
        int page, int size, String sortBy, String direction);

    InstructorResponseDTO get(Integer id);

    InstructorResponseDTO save(InstructorRequestDTO dto);

    InstructorResponseDTO update(Integer id, InstructorRequestDTO dto);

    void delete(Integer id);

    void softDelete(Integer id);

    void activate(Integer id);

    void deactivate(Integer id);
}
