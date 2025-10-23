import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.List;
import java.util.Optional;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    /**
     * Find all leave applications.
     * @return List of Leave.
     */
    public List<Leave> findAllLeaves() {
        return leaveRepository.findAll();
    }

    /**
     * Find leave application by ID.
     * @param id the ID of the leave application.
     * @return Optional of Leave.
     */
    public Optional<Leave> findLeaveById(Long id) {
        return leaveRepository.findById(id);
    }

    /**
     * Create a new leave application.
     * @param leave the leave application to create.
     * @return the created leave application.
     */
    @Transactional
    public Leave createLeave(Leave leave) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        leave.setEmployeeEmail(userDetails.getUsername());
        return leaveRepository.save(leave);
    }

    /**
     * Update an existing leave application.
     * @param id the ID of the leave application to update.
     * @param leave the updated leave application details.
     * @return the updated leave application.
     */
    @Transactional
    public Leave updateLeave(Long id, Leave leave) {
        return leaveRepository.findById(id)
                .map(existingLeave -> {
                    existingLeave.setStartDate(leave.getStartDate());
                    existingLeave.setEndDate(leave.getEndDate());
                    existingLeave.setStatus(leave.getStatus());
                    return leaveRepository.save(existingLeave);
                }).orElseThrow(() -> new RuntimeException("Leave not found with id: " + id));
    }

    /**
     * Delete a leave application by ID.
     * @param id the ID of the leave application to delete.
     */
    @Transactional
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }

    /**
     * Approve a leave application.
     * @param id the ID of the leave application to approve.
     * @param status the status to set (approved/rejected).
     * @return the approved leave application.
     */
    @Transactional
    public Leave approveLeave(Long id, String status) {
        return leaveRepository.findById(id)
                .map(leave -> {
                    leave.setStatus(status);
                    return leaveRepository.save(leave);
                }).orElseThrow(() -> new RuntimeException("Leave not found with id: " + id));
    }
}