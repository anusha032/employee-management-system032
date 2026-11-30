package com.example.employee.service;
import com.example.employee.dto.EmployeeDTO; import java.math.BigDecimal; import java.util.List;
public interface EmployeeService {
 EmployeeDTO addEmployee(EmployeeDTO dto); List<EmployeeDTO> getAllEmployees(); EmployeeDTO getEmployeeById(Long empNo);
 EmployeeDTO updateEmployee(Long empNo,EmployeeDTO dto); void deleteEmployee(Long empNo);
 List<EmployeeDTO> findByPrefix(String letter); List<EmployeeDTO> findByExperience(int years); List<EmployeeDTO> findByMinimumSalary(BigDecimal minSalary);
}