package Data.Student.Repository;

import Data.Student.Model.Course;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface CourseRepo extends JpaRepository<Course, Integer> {

    List<Course> findByDeletedFalse();

    @Query("SELECT c FROM Course c WHERE c.deleted = false AND (" +
        "LOWER(c.coursename) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(c.department) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "CAST(c.duration AS string) LIKE CONCAT('%', :search, '%'))")
    Page<Course> searchAllColumns(@Param("search") String search, Pageable pageable);

    Page<Course> findByDeletedFalse(Pageable pageable);

//filter
@Query("SELECT c FROM Course c WHERE c.deleted = false " +

       //SEARCH (optional)
    "AND (:search IS NULL OR (" +
    "LOWER(c.coursename) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(c.department) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "CAST(c.duration AS string) LIKE CONCAT('%', :search, '%')" +
    ")) " +

       //FILTER (optional)
    "AND (:department IS NULL OR LOWER(c.department) = LOWER(:department)) " +
    "AND (:active IS NULL OR c.active = :active)")

Page<Course> filterAndSearch(
        @Param("search") String search,
        @Param("department") String department,
        @Param("active") Boolean active,
        Pageable pageable);


    List<Course> findByActiveTrueAndDeletedFalse();

    List<Course> findByDepartmentAndDeletedFalse(String department);

    boolean existsByCoursename(String coursename);


}