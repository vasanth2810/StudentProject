package Data.Student.Repository;

import Data.Student.Model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepo extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentId(Integer studentId);

    List<Enrollment> findByCourseId(Integer courseId);

    List<Enrollment> findByBatchId(Long batchId);

    boolean existsByStudentIdAndCourseIdAndBatchId(Integer studentId, Integer courseId, Long batchId);
}
