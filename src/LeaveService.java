import com.example.oa_system.employee_management.Employee;
import com.example.oa_system.employee_management.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Find all leave applications.
     * @return List of all leave applications.
     */
    public List<Leave> findAllLeaves() {
        return leaveRepository.findAll();
    }

    /**
     * Find a leave application by its ID.
     * @param id the ID of the leave application.
     * @return Optional of Leave.
     */
    public Optional<Leave> findLeaveById(Long id) {
        return leaveRepository.findById(id);
    }

    /**
     * Create a new leave application.
     * @param leave the leave application to create.
     * @return The created leave application.
     */
    @Transactional
    public Leave createLeave(Leave leave) {
        Employee employee = employeeRepository.findById(leave.getEmployee().getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        leave.setEmployee(employee);
        return leaveRepository.save(leave);
    }

    /**
     * Update an existing leave application.
     * @param id the ID of the leave application to update.
     * @param leave the updated leave application details.
     * @return The updated leave application.
     */
    @Transactional
    public Leave updateLeave(Long id, Leave leave) {
        return leaveRepository.findById(id)
                .map(existingLeave -> {
                    existingLeave.setStartDate(leave.getStartDate());
                    existingLeave.setEndDate(leave.getEndDate());
                    existingLeave.setStatus(leave.getStatus());
                    return leaveRepository.save(existingLeave);
                }).orElseThrow(() -> new RuntimeException("Leave not found"));
    }

    /**
     * Delete a leave application by its ID.
     * @param id the ID of the leave application to delete.
     */
    @Transactional
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }

    /**
     * Approve a leave application.
     * @param id the ID of the leave application to approve.
     * @param status the new status of the leave application.
     * @return The approved leave application.
     */
    @Transactional
    public Leave approveLeave(Long id, String status) {
        return leaveRepository.findById(id)
                .map(leave -> {
                    leave.setStatus(status);
                    return leaveRepository.save(leave);
                }).orElseThrow(() -> new RuntimeException("Leave not found"));
    }
}