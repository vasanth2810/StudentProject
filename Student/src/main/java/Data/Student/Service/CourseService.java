package Data.Student.Service;

import Data.Student.DTO.CourseRequestDTO;
import Data.Student.DTO.CourseResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CourseService {

    List<CourseResponseDTO> listAll();

    //Page<CourseResponseDTO> listAll(String search, int page, int size);

    //Page<CourseResponseDTO> filterCourses(String search, String department, Boolean active, int page, int size);

Page<CourseResponseDTO> getCourses(
        String search, String department, Boolean active,
        int page, int size, String sortBy, String direction);
    List<CourseResponseDTO> listActiveCourses();

    CourseResponseDTO get(Integer id);

    CourseResponseDTO save(CourseRequestDTO dto);

    CourseResponseDTO update(Integer id, CourseRequestDTO dto);

    void delete(Integer id);

    void softDelete(Integer id);

    void activate(Integer id);

    void deactivate(Integer id);
}
