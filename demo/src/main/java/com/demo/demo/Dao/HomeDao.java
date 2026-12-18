package com.demo.demo.Dao;

import org.springframework.stereotype.Repository;
import Entity.Employee;

import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HomeDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean create(Employee employee) {

        String sql = "INSERT INTO EMP (id, name, dept, salary,email,phone) VALUES (?, ?, ?, ?, ?, ?)";

        Object[] args = {employee.getId(),employee.getName(),employee.getDept(),employee.getSalary(),employee.getEmail(),employee.getPhone()};

        if(jdbcTemplate.update(sql, args)>0) {
            return true;
        } else {
            return false;
        }
    }






    public boolean update(Employee employee) {

        String sql = "UPDATE EMP SET name=?, dept=?, salary=?, email=?, phone=? WHERE id=?";

        Object[] args = {employee.getName(), employee.getDept(), employee.getSalary(), employee.getEmail(), employee.getPhone(), employee.getId()};

        if(jdbcTemplate.update(sql, args)>0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean delete(int id) {

        String sql = "DELETE FROM EMP WHERE id=?";

        if(jdbcTemplate.update(sql, id)>0) {
            return true;
        } else {
            return false;
        }
    }

public Employee viewUserById(int id) {

        String sql = "SELECT * FROM EMP WHERE id=?";

        return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs, rowNum) ->
                new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dept"),
                        rs.getFloat("salary"),
                        rs.getString("email"),
                        rs.getString("phone")
                ));
    }



    public List<Employee> selectAll() {

        String sql = "SELECT * FROM EMP";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dept"),
                        rs.getFloat("salary"),
                        rs.getString("email"),
                        rs.getString("phone")
                ));
    }


}
