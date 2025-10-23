import com.example.oa_system.model.Leave;
import com.example.oa_system.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    /**
     * Get all leaves.
     * 
     * @return List of all leaves.
     */
    @GetMapping("/")
    public ResponseEntity<List<Leave>> getAllLeaves() {
        List<Leave> leaves = leaveService.findAllLeaves();
        return ResponseEntity.ok(leaves);
    }

    /**
     * Create a new leave application.
     * 
     * @param leave The leave details to create.
     * @return The created leave.
     */
    @PostMapping("/apply")
    public ResponseEntity<Leave> applyLeave(@RequestBody Leave leave) {
        Leave newLeave = leaveService.applyLeave(leave);
        return ResponseEntity.ok(newLeave);
    }

    /**
     * Approve a leave application.
     * 
     * @param leaveId The ID of the leave to approve.
     * @return The approved leave.
     */
    @PutMapping("/approve/{id}")
    public ResponseEntity<Leave> approveLeave(@PathVariable Long leaveId) {
        Leave approvedLeave = leaveService.approveLeave(leaveId);
        return ResponseEntity.ok(approvedLeave);
    }

    /**
     * Reject a leave application.
     * 
     * @param leaveId The ID of the leave to reject.
     * @return The rejected leave.
     */
    @PutMapping("/reject/{id}")
    public ResponseEntity<Leave> rejectLeave(@PathVariable Long leaveId) {
        Leave rejectedLeave = leaveService.rejectLeave(leaveId);
        return ResponseEntity.ok(rejectedLeave);
    }

    /**
     * Update a leave application.
     * 
     * @param leaveId The ID of the leave to update.
     * @param leave The updated leave details.
     * @return The updated leave.
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<Leave> updateLeave(@PathVariable Long leaveId, @RequestBody Leave leave) {
        Leave updatedLeave = leaveService.updateLeave(leaveId, leave);
        return ResponseEntity.ok(updatedLeave);
    }

    /**
     * Delete a leave application.
     * 
     * @param leaveId The ID of the leave to delete.
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteLeave(@PathVariable Long leaveId) {
        leaveService.deleteLeave(leaveId);
        return ResponseEntity.ok().build();
    }
}