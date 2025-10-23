import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@Component
public class ApplicationRunnerImpl implements ApplicationRunner {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private LeaveService leaveService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        // Initialize default admin user
        employeeService.createEmployee("admin", "admin", "admin@example.com", "Admin", "password", true);

        // Reset annual leave on January 1st
        if (LocalDate.now().getMonthValue() == 1) && leaveService.resetAnnualLeave();
    }
}