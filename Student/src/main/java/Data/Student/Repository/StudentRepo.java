package Data.Student.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Data.Student.Model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    List<Student> findByDeletedFalse();

}
