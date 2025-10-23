import com.example.oa.system.employee.Employee;
import com.example.oa.system.performanceappraisal.entity.PerformanceAppraisal;
import com.example.oa.system.performanceappraisal.repository.PerformanceAppraisalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PerformanceAppraisalService {

    @Autowired
    private PerformanceAppraisalRepository performanceAppraisalRepository;

    /**
     * Create a new performance appraisal.
     *
     * @param performanceAppraisal the performance appraisal to create
     * @return the created performance appraisal
     */
    @Transactional
    public PerformanceAppraisal createPerformanceAppraisal(PerformanceAppraisal performanceAppraisal) {
        return performanceAppraisalRepository.save(performanceAppraisal);
    }

    /**
     * Update an existing performance appraisal.
     *
     * @param performanceAppraisal the performance appraisal to update
     * @return the updated performance appraisal
     */
    @Transactional
    public PerformanceAppraisal updatePerformanceAppraisal(PerformanceAppraisal performanceAppraisal) {
        return performanceAppraisalRepository.save(performanceAppraisal);
    }

    /**
     * Get a performance appraisal by ID.
     *
     * @param id the ID of the performance appraisal
     * @return the performance appraisal
     */
    @Transactional(readOnly = true)
    public Optional<PerformanceAppraisal> getPerformanceAppraisalById(Long id) {
        return performanceAppraisalRepository.findById(id);
    }

    /**
     * Get all performance appraisals.
     *
     * @return the list of all performance appraisals
     */
    @Transactional(readOnly = true)
    public List<PerformanceAppraisal> getAllPerformanceAppraisals() {
        return performanceAppraisalRepository.findAll();
    }

    /**
     * Delete a performance appraisal by ID.
     *
     * @param id the ID of the performance appraisal to delete
     */
    @Transactional
    public void deletePerformanceAppraisal(Long id) {
        performanceAppraisalRepository.deleteById(id);
    }
}