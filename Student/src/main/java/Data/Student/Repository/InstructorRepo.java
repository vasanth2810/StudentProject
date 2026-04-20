package Data.Student.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Data.Student.Model.Instructor;

public interface InstructorRepo extends JpaRepository<Instructor, Integer> {

    List<Instructor> findByDeletedFalse();

    Page<Instructor> findByDeletedFalse(Pageable pageable);

    boolean existsByEmail(String email);

    Optional<Instructor> findTopByOrderByIdDesc();

    @Query("SELECT i FROM Instructor i WHERE i.deleted = false AND (" +
        "LOWER(i.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(i.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(i.instructorCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(i.address) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(i.city) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(i.state) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(i.country) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "CAST(i.age AS string) LIKE CONCAT('%', :search, '%'))")
    Page<Instructor> searchAllColumns(@Param("search") String search, Pageable pageable);

    @Query("SELECT i FROM Instructor i WHERE i.deleted = false " +

       //SEARCH (optional)
    "AND (:search IS NULL OR (" +
    "LOWER(i.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(i.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(i.instructorCode) LIKE LOWER(CONCAT('%', :search, '%'))" +
    ")) " +

       //FILTER (optional)
    "AND (:city IS NULL OR LOWER(i.city) = LOWER(:city)) " +
    "AND (:state IS NULL OR LOWER(i.state) = LOWER(:state)) " +
    "AND (:active IS NULL OR i.active = :active)")

Page<Instructor> filterAndSearch(
        @Param("search") String search,
        @Param("city") String city,
        @Param("state") String state,
        @Param("active") Boolean active,
        Pageable pageable);
}
