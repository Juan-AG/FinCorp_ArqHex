package com.fincorp.domain.model;
public class Credit{
private Long id;private String employeeName;private double salary;private double amount;private String status;
public Credit(Long id,String n,double s,double a,String st){this.id=id;this.employeeName=n;this.salary=s;this.amount=a;this.status=st;}
public Long getId(){return id;}public String getEmployeeName(){return employeeName;}
public double getSalary(){return salary;}public double getAmount(){return amount;}
public String getStatus(){return status;}
}