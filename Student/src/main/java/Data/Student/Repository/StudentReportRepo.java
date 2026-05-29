package Data.Student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Data.Student.Model.StudentReport;

@Repository
public interface StudentReportRepo extends JpaRepository<StudentReport, Long> {
}
