package Data.Student.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import Data.Student.DTO.StudentDto;
import Data.Student.DTO.StudentReportDto;
import Data.Student.DTO.StudentRequestDTO;

public interface StudentService {

    List<StudentDto> listAll();

    Page<StudentDto> getStudents(
        String search, String city, String state, Boolean active,
        int page, int size, String sortBy, String direction);

    StudentDto save(StudentRequestDTO dto);

    StudentDto update(Integer id, StudentRequestDTO dto);

    StudentDto get(Integer id);

    void delete(Integer id);

    void softDelete(Integer id);

    List<StudentDto> findDeletedByFalse();

    void activate(Integer id);
    void deactivate(Integer id);

    StudentReportDto bulkUpload(MultipartFile file);

    byte[] exportToExcel();

    List<StudentReportDto> getReports();
}
