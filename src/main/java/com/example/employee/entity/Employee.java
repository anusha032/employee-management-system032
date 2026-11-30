package com.example.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal; import java.time.LocalDate;
@Entity @Table(name="employee")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="empno") private Long empNo;
 @NotBlank @Column(name="emp_name",nullable=false,length=100) private String empName;
 @NotNull @PastOrPresent @Column(name="doj",nullable=false) private LocalDate doj;
 @NotBlank @Column(name="gender",nullable=false,length=10) private String gender;
 @NotNull @DecimalMin("0.01") @Column(name="bsalary",nullable=false,precision=10,scale=2) private BigDecimal bsalary;
 public Employee(){}
 public Employee(Long empNo,String empName,LocalDate doj,String gender,BigDecimal bsalary){this.empNo=empNo;this.empName=empName;this.doj=doj;this.gender=gender;this.bsalary=bsalary;}
 public Long getEmpNo(){return empNo;} public void setEmpNo(Long v){empNo=v;}
 public String getEmpName(){return empName;} public void setEmpName(String v){empName=v;}
 public LocalDate getDoj(){return doj;} public void setDoj(LocalDate v){doj=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public BigDecimal getBsalary(){return bsalary;} public void setBsalary(BigDecimal v){bsalary=v;}
}