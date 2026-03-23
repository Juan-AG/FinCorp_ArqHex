package com.fincorp.infrastructure.persistence.entity;
import jakarta.persistence.*;
@Entity public class CreditEntity{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
public Long id;
public String employeeName;public double salary;public double amount;public String status;
}