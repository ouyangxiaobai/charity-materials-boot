package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.Employee;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.pojo.User;

import java.util.List;

public interface EmployeeService {

   BaseResult updateEmployee(Employee employee);


    BaseResult insertEmployee(Employee employee);


    Employee findEmployeeByUserId(User user);

    List findUserList(String userName);


    int countUser(String username);


    BaseResult deleteUser(String userName);

}
