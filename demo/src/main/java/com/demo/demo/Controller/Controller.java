package com.demo.demo.Controller;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import Entity.Employee;
import com.demo.demo.Service.HomeService;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class Controller {
    @Autowired
    private  HomeService homeService;





    
@RequestMapping(value = "/create", method = RequestMethod.POST)
public boolean create(@RequestBody Employee employee) {

    return homeService.create(employee);

}


@RequestMapping(value = "/update", method = RequestMethod.PUT)
public boolean update(@RequestBody Employee employee) {

    return homeService.update(employee);
}




@RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
public boolean getMethodName(@PathVariable int id) {
    return homeService.delete(id);
}

@RequestMapping(value = "/viewUserById/{id}", method = RequestMethod.GET)
public Employee viewUserById(@PathVariable int id) {
    return homeService.viewUserById(id);
}



@RequestMapping(value = "/selectAll", method = RequestMethod.GET)
public List<Employee> selectAll() {
    return homeService.selectAll();
}



}