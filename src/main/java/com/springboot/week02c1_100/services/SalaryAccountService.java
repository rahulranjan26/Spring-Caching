package com.springboot.week02c1_100.services;


import com.springboot.week02c1_100.entities.Employee;
import com.springboot.week02c1_100.entities.SalaryAccount;

public interface SalaryAccountService {
    void createAccount(Employee employee);

    SalaryAccount incrementBalance(Long accountId);
}
