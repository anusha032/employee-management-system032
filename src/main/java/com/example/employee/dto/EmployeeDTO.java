package com.example.employee.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDate;
public class EmployeeDTO {
 private Long empNo;
 @NotBlank(message="Employee name is required") private String empName;
 @NotNull(message="Date of joining is required") @PastOrPresent(message="Date of joining cannot be in the future") private LocalDate doj;
 @NotBlank(message="Please select a gender") private String gender;
 @NotNull(message="Basic salary is required") @DecimalMin(value="0.01",message="Basic salary must be greater than zero") private BigDecimal bsalary;
 public EmployeeDTO(){}
 public EmployeeDTO(Long empNo,String empName,LocalDate doj,String gender,BigDecimal bsalary){this.empNo=empNo;this.empName=empName;this.doj=doj;this.gender=gender;this.bsalary=bsalary;}
 public Long getEmpNo(){return empNo;} public void setEmpNo(Long v){empNo=v;}
 public String getEmpName(){return empName;} public void setEmpName(String v){empName=v;}
 public LocalDate getDoj(){return doj;} public void setDoj(LocalDate v){doj=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public BigDecimal getBsalary(){return bsalary;} public void setBsalary(BigDecimal v){bsalary=v;}
}