package com.example.autowiredAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Manager {
    //    @Autowired
    private Employee employee;      // field injection


    @Autowired
    public Manager(Employee employee) {     // constructor injection
        this.employee = employee;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "employee=" + employee +
                '}';
    }
}
