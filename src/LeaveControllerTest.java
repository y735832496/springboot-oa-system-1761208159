import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class LeaveControllerTest {

    @Autowired
    private LeaveController leaveController;

    @BeforeEach
    public void setUp() {
        // Setup for tests
    }

    /**
     * Test for applying leave.
     */
    @Test
    public void testApplyLeave() {
        // Mock data for testing
        LeaveApplication leaveApplication = new LeaveApplication();
        leaveApplication.setEmployeeId(1L);
        leaveApplication.setStartDate(new Date());
        leaveApplication.setEndDate(new Date());
        leaveApplication.setReason("Personal reasons");

        ResponseEntity<String> response = leaveController.applyLeave(leaveApplication);

        assertEquals("Leave applied successfully", response.getBody());
    }

    /**
     * Test for approving leave.
     */
    @Test
    public void testApproveLeave() {
        // Mock data for testing
        Long leaveApplicationId = 1L;

        ResponseEntity<String> response = leaveController.approveLeave(leaveApplicationId);

        assertEquals("Leave approved successfully", response.getBody());
    }

    /**
     * Test for rejecting leave.
     */
    @Test
    public void testRejectLeave() {
        // Mock data for testing
        Long leaveApplicationId = 1L;

        ResponseEntity<String> response = leaveController.rejectLeave(leaveApplicationId);

        assertEquals("Leave rejected successfully", response.getBody());
    }
}