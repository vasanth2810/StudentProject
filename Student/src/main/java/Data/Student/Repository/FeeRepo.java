package Data.Student.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import Data.Student.Model.Fee;

@Repository
public interface FeeRepo extends JpaRepository<Fee, Long> {

    List<Fee> findByDeletedFalse();

    Page<Fee> findByDeletedFalse(Pageable pageable);

    boolean existsByFeeCode(String feeCode);

    @Query("SELECT f FROM Fee f WHERE f.deleted = false AND (" +
           "LOWER(f.feeCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.studentCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.studentName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.courseName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.batchName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(f.status) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Fee> searchAllColumns(@Param("search") String search, Pageable pageable);
}
