package Data.Student.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import Data.Student.Model.User;

public interface UserRepo extends JpaRepository<User, Integer> {

    // Find active (non-deleted) users
    List<User> findByDeletedFalse();

    // Find user by email (for login / duplicate check)
    Optional<User> findByEmail(String email);

    // Find users by course
    //List<User> findByCourseAndDeletedFalse(String course);

    // Check if email already exists
    boolean existsByEmail(String email);

    //Collection<UserResponseDTO> findByCourseAndDeletedFalse(String course);

    //public Object findByCourseAndDeletedFalse(String course);
}

