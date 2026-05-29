package Data.Student.Service;

import Data.Student.DTO.EnrollmentDto;
import Data.Student.DTO.EnrollmentRequestDTO;

import java.util.List;

public interface EnrollmentService {
    EnrollmentDto enroll(EnrollmentRequestDTO dto);
    List<EnrollmentDto> getAll();
    List<EnrollmentDto> getByStudent(Integer studentId);
    List<EnrollmentDto> getByCourse(Integer courseId);
    List<EnrollmentDto> getByBatch(Long batchId);
    void delete(Long id);
}
