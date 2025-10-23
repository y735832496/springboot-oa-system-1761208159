import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerformanceAppraisalRepository extends JpaRepository<PerformanceAppraisal, Long> {
    Optional<PerformanceAppraisal> findByEmployeeId(Long employeeId);
}