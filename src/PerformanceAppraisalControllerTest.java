import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.oa.system.modules.EmployeeManagement.Employee;
import com.example.oa.system.modules.EmployeeManagement.EmployeeService;
import com.example.oa.system.modules.PerformanceAppraisal.PerformanceAppraisal;
import com.example.oa.system.modules.PerformanceAppraisal.PerformanceAppraisalController;
import com.example.oa.system.modules.PerformanceAppraisal.PerformanceAppraisalService;
import com.example.oa.system.modules.LeaveManagement.Leave;
import com.example.oa.system.modules.LeaveManagement.LeaveService;

import java.util.Optional;

@SpringBootTest
@Import({PerformanceAppraisalController.class, PerformanceAppraisalService.class})
public class PerformanceAppraisalControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @MockBean
    private PerformanceAppraisalService performanceAppraisalService;

    @MockBean
    private EmployeeService employeeService;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testCreatePerformanceAppraisal() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        PerformanceAppraisal performanceAppraisal = new PerformanceAppraisal();
        performanceAppraisal.setEmployee(employee);
        given(performanceAppraisalService.save(performanceAppraisal)).willReturn(performanceAppraisal);

        mockMvc.perform(post("/api/performance-appraisals")
                .contentType("application/json")
                .content("{\"employeeId\": 1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employee.id").value(1));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testGetPerformanceAppraisal() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        PerformanceAppraisal performanceAppraisal = new PerformanceAppraisal();
        performanceAppraisal.setId(1L);
        performanceAppraisal.setEmployee(employee);
        given(performanceAppraisalService.findById(1L)).willReturn(Optional.of(performanceAppraisal));

        mockMvc.perform(get("/api/performance-appraisals/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testUpdatePerformanceAppraisal() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        PerformanceAppraisal performanceAppraisal = new PerformanceAppraisal();
        performanceAppraisal.setId(1L);
        performanceAppraisal.setEmployee(employee);
        given(performanceAppraisalService.findById(1L)).willReturn(Optional.of(performanceAppraisal));
        given(performanceAppraisalService.save(performanceAppraisal)).willReturn(performanceAppraisal);

        mockMvc.perform(put("/api/performance-appraisals/1")
                .contentType("application/json")
                .content("{\"employeeId\": 1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testDeletePerformanceAppraisal() throws Exception {
        mockMvc.perform(delete("/api/performance-appraisals/1"))
                .andExpect(status().isOk());
    }
}