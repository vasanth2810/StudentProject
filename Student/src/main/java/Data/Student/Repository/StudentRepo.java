package Data.Student.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import org.springframework.data.repository.query.Param;

import Data.Student.Model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    List<Student> findByDeletedFalse();

    Page<Student> findByDeletedFalse(Pageable pageable);

    @Query("SELECT s FROM Student s WHERE s.deleted = false AND (" +
        "LOWER(s.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(s.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(s.address) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(s.city) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(s.state) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(s.country) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "CAST(s.pincode AS string) LIKE CONCAT('%', :search, '%') OR " +
        "CAST(s.age AS string) LIKE CONCAT('%', :search, '%'))")
    Page<Student> searchAllColumns(@Param("search") String search, Pageable pageable);

//FILTER
    @Query("SELECT s FROM Student s WHERE s.deleted = false " +

       //SEARCH BLOCK
    "AND (:search IS NULL OR (" +
    "LOWER(s.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(s.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :search, '%'))" +
    ")) " +

       //FILTER BLOCK
    "AND (:city IS NULL OR LOWER(s.city) = LOWER(:city)) " +
    "AND (:state IS NULL OR LOWER(s.state) = LOWER(:state)) " +
    "AND (:active IS NULL OR s.active = :active)")
Page<Student> filterAndSearch(
        @Param("search") String search,
        @Param("city") String city,
        @Param("state") String state,
        @Param("active") Boolean active,
        Pageable pageable);

    // @Query("SELECT s.studentCode FROM Student s ORDER BY s.id DESC LIMIT 1")
    // Optional<String> findLastStudentCode();
    Optional<Student> findTopByOrderByIdDesc();

    boolean existsByEmail(String email);
}
