import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeService employeeService;

    @BeforeEach
    public void setUp() {
        // Setup necessary mock data or configurations
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testCreateEmployee() throws Exception {
        // Mock data setup
        Employee employee = new Employee();
        employee.setName("John Doe");
        employee.setDepartment("IT");
        given(employeeService.createEmployee(employee)).willReturn(employee);

        mockMvc.perform(post("/employees")
                .contentType("application/json")
                .content("{\"name\":\"John Doe\", \"department\":\"IT\"}"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testUpdateEmployee() throws Exception {
        // Mock data setup
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("John Doe Updated");
        employee.setDepartment("HR");
        given(employeeService.updateEmployee(1L, employee)).willReturn(employee);

        mockMvc.perform(put("/employees/1")
                .contentType("application/json")
                .content("{\"name\":\"John Doe Updated\", \"department\":\"HR\"}"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testDeleteEmployee() throws Exception {
        mockMvc.perform(delete("/employees/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testGetEmployee() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("John Doe");
        employee.setDepartment("IT");
        given(employeeService.getEmployeeById(1L)).willReturn(employee);

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testGetAllEmployees() throws Exception {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1L, "John Doe", "IT"));
        employees.add(new Employee(2L, "Jane Doe", "Finance"));
        given(employeeService.getAllEmployees()).willReturn(employees);

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk());
    }
}