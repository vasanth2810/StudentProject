package Data.Student.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import Data.Student.DTO.StudentDto;
import Data.Student.DTO.StudentRequestDTO;



@Service
public interface StudentService {

    
    List<StudentDto> listAll();

    StudentDto save(StudentRequestDTO dto);

    StudentDto update(Integer id, StudentRequestDTO dto);

    StudentDto get(Integer id);

    void delete(Integer id);

    void softDelete(Integer id);
    
    List<StudentDto> findDeletedByFalse();
}
