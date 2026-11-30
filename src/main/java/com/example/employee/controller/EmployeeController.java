package com.example.employee.controller;
import com.example.employee.dto.EmployeeDTO; import com.example.employee.service.EmployeeService; import jakarta.validation.Valid; import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus; import org.springframework.validation.annotation.Validated; import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal; import java.util.List;
@RestController @RequestMapping("/api/v1/employees") @Validated
public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public EmployeeDTO addEmployee(@Valid @RequestBody EmployeeDTO dto){return service.addEmployee(dto);}
 @GetMapping public List<EmployeeDTO> getAllEmployees(){return service.getAllEmployees();}
 @GetMapping("/{empNo}") public EmployeeDTO getEmployeeById(@PathVariable @Min(1) Long empNo){return service.getEmployeeById(empNo);}
 @PutMapping("/{empNo}") public EmployeeDTO updateEmployee(@PathVariable @Min(1) Long empNo,@Valid @RequestBody EmployeeDTO dto){return service.updateEmployee(empNo,dto);}
 @DeleteMapping("/{empNo}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteEmployee(@PathVariable @Min(1) Long empNo){service.deleteEmployee(empNo);}
 @GetMapping("/reports/prefix") public List<EmployeeDTO> reportByPrefix(@RequestParam @NotBlank String letter){return service.findByPrefix(letter);}
 @GetMapping("/reports/experience") public List<EmployeeDTO> reportByExperience(@RequestParam @Min(0) int years){return service.findByExperience(years);}
 @GetMapping("/reports/salary") public List<EmployeeDTO> reportBySalary(@RequestParam @DecimalMin("0.01") BigDecimal minSalary){return service.findByMinimumSalary(minSalary);}
}