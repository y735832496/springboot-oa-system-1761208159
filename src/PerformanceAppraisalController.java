import com.example.oa.system.model.PerformanceAppraisal;
import com.example.oa.system.service.PerformanceAppraisalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/performance")
public class PerformanceAppraisalController {

    @Autowired
    private PerformanceAppraisalService performanceAppraisalService;

    /**
     * Create a new performance appraisal.
     * 
     * @param performanceAppraisal The performance appraisal details.
     * @return The created performance appraisal.
     */
    @PostMapping("/")
    public ResponseEntity<PerformanceAppraisal> createPerformanceAppraisal(@RequestBody PerformanceAppraisal performanceAppraisal) {
        try {
            PerformanceAppraisal newAppraisal = performanceAppraisalService.save(performanceAppraisal);
            return ResponseEntity.ok(newAppraisal);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Update an existing performance appraisal.
     * 
     * @param id The id of the performance appraisal to update.
     * @param performanceAppraisal The updated performance appraisal details.
     * @return The updated performance appraisal.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PerformanceAppraisal> updatePerformanceAppraisal(@PathVariable Long id, @RequestBody PerformanceAppraisal performanceAppraisal) {
        try {
            PerformanceAppraisal updatedAppraisal = performanceAppraisalService.update(id, performanceAppraisal);
            return ResponseEntity.ok(updatedAppraisal);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Get a performance appraisal by id.
     * 
     * @param id The id of the performance appraisal.
     * @return The performance appraisal details.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PerformanceAppraisal> getPerformanceAppraisalById(@PathVariable Long id) {
        try {
            PerformanceAppraisal performanceAppraisal = performanceAppraisalService.findById(id);
            return ResponseEntity.ok(performanceAppraisal);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Get all performance appraisals.
     * 
     * @return A list of all performance appraisals.
     */
    @GetMapping("/")
    public ResponseEntity<List<PerformanceAppraisal>> getAllPerformanceAppraisals() {
        try {
            List<PerformanceAppraisal> appraisals = performanceAppraisalService.findAll();
            return ResponseEntity.ok(appraisals);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Delete a performance appraisal by id.
     * 
     * @param id The id of the performance appraisal to delete.
     * @return A response indicating the deletion status.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerformanceAppraisal(@PathVariable Long id) {
        try {
            performanceAppraisalService.deleteById(id);
            return ResponseEntity.ok().build();
        ();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}