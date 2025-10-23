import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EntityScan("com.example.oa.system.models")
@EnableJpaRepositories("com.example.oa.system.repositories")
public class SpringBootOASystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootOASystemApplication.class, args);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

@RestController
class ApplicationRunnerImpl implements org.springframework.boot.ApplicationArgumentsRunner {
    @Override
    public void run(ApplicationArguments args) {
        // Initialization logic here
    }
}

@Configuration
@EnableWebSecurity
class SecurityConfig extends WebSecurityConfigurerAdapter {
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeRequests()
            .anyRequest().authenticated()
            .and()
            .httpBasic();
    }
}

package com.example.oa.system.models;

import javax.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    // Getters and Setters
}

@Entity
@Table(name = "performance_appraisals")
public class PerformanceAppraisal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Employee employee;

    @Column(nullable = false)
    private String review;

    // Getters and Setters
}

@Entity
@Table(name = "leaves")
public class Leave {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Employee employee;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private Integer days;

    // Getters and Setters
}

package com.example.oa.system.repositories;

import com.example.oa.system.models.Employee;
import com.example.oa.system.models.PerformanceAppraisal;
import com.example.oa.system.models.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

public interface PerformanceAppraisalRepository extends JpaRepository<PerformanceAppraisal, Long> {
}

public interface LeaveRepository extends JpaRepository<Leave, Long> {
}

package com.example.oa.system.services;

import com.example.oa.system.models.Employee;
import com.example.oa.system.models.PerformanceAppraisal;
import com.example.oa.system.models.Leave;
import com.example.oa.system.repositories.EmployeeRepository;
import com.example.oa.system.repositories.PerformanceAppraisalRepository;
import com.example.oa.system.repositories.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;

    @Transactional
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Transactional
    public Employee updateEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}

@Service
public class PerformanceAppraisalService {
    @Autowired
    private PerformanceAppraisalRepository repository;

    @Transactional
    public PerformanceAppraisal createAppraisal(PerformanceAppraisal appraisal) {
        return repository.save(appraisal);
    }

    @Transactional
    public PerformanceAppraisal updateAppraisal(PerformanceAppraisal appraisal) {
        return repository.save(appraisal);
    }

    @Transactional
    public void deleteAppraisal(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public Optional<PerformanceAppraisal> getAppraisalById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public List<PerformanceAppraisal> getAllAppraisals() {
        return repository.findAll();
    }
}

@Service
public class LeaveService {
    @Autowired
    private LeaveRepository repository;

    @Transactional
    public Leave applyLeave(Leave leave) {
        return repository.save(leave);
    }

    @Transactional
    public Leave updateLeave(Leave leave) {
        return repository.save(leave);
    }

    @Transactional
    public void cancelLeave(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public Optional<Leave> getLeaveById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public List<Leave> getAllLeaves() {
        return repository.findAll();
    }
}

package com.example.oa.system.controllers;

import com.example.oa.system.models.Employee;
import com.example.oa.system.models.PerformanceAppraisal;
import com.example.oa.system.models.Leave;
import com.example.oa.system.services.EmployeeService;
import com.example.oa.system.services.PerformanceAppraisalService;
import com.example.oa.system.services.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @PostMapping("/employees")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee created = service.createEmployee(employee);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        employee.setId(id);
        Employee updated = service.updateEmployee(employee);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEmployeeById(id).orElse(null));
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(service.getAllEmployees());
    }
}

@RestController
@RequestMapping("/api")
public class PerformanceAppraisalController {
    @Autowired
    private PerformanceAppraisalService service;

    @PostMapping("/appraisals")
    public ResponseEntity<PerformanceAppraisal> createAppraisal(@RequestBody PerformanceAppraisal appraisal) {
        PerformanceAppraisal created = service.createAppraisal(appraisal);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/appraisals/{id}")
    public ResponseEntity<PerformanceAppraisal> updateAppraisal(@PathVariable Long id, @RequestBody PerformanceAppraisal appraisal) {
        appraisal.setId(id);
        PerformanceAppraisal updated = service.updateAppraisal(appraisal);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/appraisals/{id}")
    public ResponseEntity<Void> deleteAppraisal(@PathVariable Long id) {
        service.deleteAppraisal(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/appraisals/{id}")
    public ResponseEntity<PerformanceAppraisal> getAppraisalById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAppraisalById(id).orElse(null));
    }

    @GetMapping("/appraisals")
    public ResponseEntity<List<PerformanceAppraisal>> getAllAppraisals() {
        return ResponseEntity.ok(service.getAllAppraisals());
    }
}

@RestController
@RequestMapping("/api")
public class LeaveController {
    @Autowired
    private LeaveService service;

    @PostMapping("/leaves")
    public ResponseEntity<Leave> applyLeave(@RequestBody Leave leave) {
        Leave applied = service.applyLeave(leave);
        return ResponseEntity.ok(applied);
    }

    @PutMapping("/leaves/{id}")
    public ResponseEntity<Leave> updateLeave(@PathVariable Long id, @RequestBody Leave leave) {
        leave.setId(id);
        Leave updated = service.updateLeave(leave);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/leaves/{id}")
    public ResponseEntity<Void> cancelLeave(@PathVariable Long id) {
        service.cancelLeave(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/leaves/{id}")
    public ResponseEntity<Leave> getLeaveById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getLeaveById(id).orElse(null));
    }

    @GetMapping("/leaves")
    public ResponseEntity<List<Leave>> getAllLeaves() {
        return ResponseEntity.ok(service.getAllLeaves());
    }
}