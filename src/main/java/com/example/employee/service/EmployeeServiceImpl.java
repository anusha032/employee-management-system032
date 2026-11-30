package com.example.employee.service;
import com.example.employee.dto.EmployeeDTO; import com.example.employee.entity.Employee; import com.example.employee.exception.ResourceNotFoundException; import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal; import java.time.LocalDate; import java.util.List;
@Service @Transactional
public class EmployeeServiceImpl implements EmployeeService {
 private final EmployeeRepository repository; public EmployeeServiceImpl(EmployeeRepository repository){this.repository=repository;}
 public EmployeeDTO addEmployee(EmployeeDTO dto){Employee e=toEntity(dto);e.setEmpNo(null);return toDTO(repository.save(e));}
 @Transactional(readOnly=true) public List<EmployeeDTO> getAllEmployees(){return repository.findAll().stream().map(this::toDTO).toList();}
 @Transactional(readOnly=true) public EmployeeDTO getEmployeeById(Long id){return toDTO(getEntity(id));}
 public EmployeeDTO updateEmployee(Long id,EmployeeDTO dto){Employee e=getEntity(id);e.setEmpName(dto.getEmpName().trim());e.setDoj(dto.getDoj());e.setGender(dto.getGender());e.setBsalary(dto.getBsalary());return toDTO(repository.save(e));}
 public void deleteEmployee(Long id){repository.delete(getEntity(id));}
 @Transactional(readOnly=true) public List<EmployeeDTO> findByPrefix(String letter){return repository.findByEmpNameStartingWithIgnoreCase(letter.trim()).stream().map(this::toDTO).toList();}
 @Transactional(readOnly=true) public List<EmployeeDTO> findByExperience(int years){if(years<0)throw new IllegalArgumentException("Years must be non-negative");LocalDate cutoff=LocalDate.now().minusYears(years);return repository.findByDojBefore(cutoff).stream().map(this::toDTO).toList();}
 @Transactional(readOnly=true) public List<EmployeeDTO> findByMinimumSalary(BigDecimal salary){return repository.findByBsalaryGreaterThanEqual(salary).stream().map(this::toDTO).toList();}
 private Employee getEntity(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found with ID: "+id));}
 private Employee toEntity(EmployeeDTO d){return new Employee(null,d.getEmpName().trim(),d.getDoj(),d.getGender(),d.getBsalary());}
 private EmployeeDTO toDTO(Employee e){return new EmployeeDTO(e.getEmpNo(),e.getEmpName(),e.getDoj(),e.getGender(),e.getBsalary());}
}