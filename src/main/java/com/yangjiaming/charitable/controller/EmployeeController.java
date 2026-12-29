package com.yangjiaming.charitable.controller;

import com.yangjiaming.charitable.pojo.Employee;
import com.yangjiaming.charitable.pojo.User;
import com.yangjiaming.charitable.service.EmployeeService;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.util.TableResult;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Resource
    private EmployeeService employeeService;


    @RequestMapping("/update")
    public BaseResult update(@RequestBody Employee employee){
        return employeeService.updateEmployee(employee);
    }


    @RequestMapping("/insert")
    public BaseResult add(@RequestBody Employee employee){
        return employeeService.insertEmployee(employee);
    }


    @RequestMapping("/findEmployee")
    public Employee findEmployee(HttpServletRequest request){
        User user = (User) request.getSession().getAttribute("user");
        return employeeService.findEmployeeByUserId(user);
    }


    @GetMapping("/userList")
    public TableResult userList(@RequestParam("userName") String userName){
        TableResult tableResult = new TableResult();
        tableResult.setRows(employeeService.findUserList(userName));
        tableResult.setTotal(employeeService.countUser(userName));
        return tableResult;
    }


    @GetMapping("/delete")
    public BaseResult delete(@RequestParam("userName") String userName){
        return employeeService.deleteUser(userName);
    }

}
