package com.demo.demo.Controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import Entity.Employee;

@org.springframework.stereotype.Controller
public class Controller {
    @ResponseBody
    @RequestMapping("/login")
    public String login() {
        return "this is login";
    }

    
    @ResponseBody
@RequestMapping("/getData/{id}/{name}/{sal}")
public String signup(
        @PathVariable("id") int id, @PathVariable("name") String name,  @PathVariable("sal") float sal) {
        return "this is id ==== "+id+" name ===== "+name+"     this is sal ===="+ sal;
    }


       @ResponseBody
@RequestMapping("/getData/{id}/{name}/{sal}/{dept}")
public Employee employee(@PathVariable("id") int id, @PathVariable("name") String name,  @PathVariable("sal") float sal , @PathVariable String dept) {
    Employee emp = new Employee(id,name,sal,dept);     
    return emp;
    }
   

}
