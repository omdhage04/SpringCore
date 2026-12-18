package com.demo.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Entity.Employee;
import com.demo.demo.Dao.HomeDao;

@Service
public class HomeService {
    @Autowired
    private HomeDao homeDao;

    public boolean create(Employee employee) {
        // Logic to create an employee
        return homeDao.create(employee);
    }
    public boolean update(Employee employee) {
        // Logic to update an employee
        return homeDao.update(employee);
    }


    public boolean delete(int id) {
        // Logic to delete an employee
        return homeDao.delete(id);
    }

    public Employee viewUserById(int id) {
        // Logic to view a user by ID
        return homeDao.viewUserById(id);
    }

    public List<Employee> selectAll() {
        // Logic to select all employees
        return homeDao.selectAll();
    }
}
