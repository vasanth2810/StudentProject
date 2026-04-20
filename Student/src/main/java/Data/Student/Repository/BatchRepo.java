package Data.Student.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import Data.Student.Model.Batch;

public interface BatchRepo extends JpaRepository<Batch, Long> {

    List<Batch> findByDeletedFalse();

    List<Batch> findByActiveTrueAndDeletedFalse();

    boolean existsByBatchName(String batchName);

    Batch findTopByBatchCodeStartingWithOrderByBatchCodeDesc(String prefix);

    Page<Batch> findByDeletedFalse(Pageable pageable);

    @Query("SELECT b FROM Batch b WHERE b.deleted = false AND (" +
        "LOWER(b.batchName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(b.batchCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "LOWER(b.status) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
        "CAST(b.startDate AS string) LIKE CONCAT('%', :search, '%') OR " +
        "CAST(b.endDate AS string) LIKE CONCAT('%', :search, '%'))")
    Page<Batch> searchAllColumns(@Param("search") String search, Pageable pageable);

//FILTER
@Query("SELECT b FROM Batch b WHERE b.deleted = false " +

       //SEARCH (optional)
    "AND (:search IS NULL OR (" +
    "LOWER(b.batchName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(b.batchCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "LOWER(b.status) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
    "CAST(b.startDate AS string) LIKE CONCAT('%', :search, '%') OR " +
    "CAST(b.endDate AS string) LIKE CONCAT('%', :search, '%')" +
    ")) " +

       //FILTER (optional)
    "AND (:status IS NULL OR LOWER(b.status) = LOWER(:status)) " +
    "AND (:active IS NULL OR b.active = :active)")

Page<Batch> filterAndSearch(
        @Param("search") String search,
        @Param("status") String status,
        @Param("active") Boolean active,
        Pageable pageable);
}

