package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.EmployeeDao;
import com.yangjiaming.charitable.dao.UserDao;
import com.yangjiaming.charitable.pojo.Employee;
import com.yangjiaming.charitable.pojo.User;
import com.yangjiaming.charitable.service.EmployeeService;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.util.ServletUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.List;

@Service("employeeSevice")
public class EmployeeServiceImpl implements EmployeeService {

    @Resource
    private EmployeeDao employeeDao;

    @Resource
    private UserDao userDao;


    @Transactional
    @Override
    public BaseResult updateEmployee(Employee employee) {
        BaseResult baseResult = new BaseResult();
        System.out.println(employee);
        if(employee.getEmployeeBirth() != null){
            employee.setEmployeeBirthStr(new SimpleDateFormat("yyyy-MM-dd").format(employee.getEmployeeBirth()));
        }
        try{
            if(employee.getEmployeeId() == null || "".equals(employee.getEmployeeId())){
                HttpSession session = ServletUtil.getRequest().getSession();
                User user = (User) session.getAttribute("user");
                employee.setUserId(user.getUserId());
                employeeDao.insertEmployee(employee);
                baseResult.setFlag(true);
                baseResult.setMsg("添加信息成功");
            }else {
                employeeDao.updateEmployee(employee);
                baseResult.setFlag(true);
                baseResult.setMsg("修改信息成功");
            }
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(true);
            baseResult.setMsg("服务器异常");
        }
        return baseResult;
    }

    @Transactional
    @Override
    public BaseResult insertEmployee(Employee employee) {
        BaseResult baseResult = new BaseResult();
        try{
            HttpSession session = ServletUtil.getRequest().getSession();
            User user = (User) session.getAttribute("user");
            employee.setUserId(user.getUserId());
            employeeDao.insertEmployee(employee);
            baseResult.setFlag(true);
            baseResult.setMsg("添加信息成功");
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(true);
            baseResult.setMsg("服务器异常");
        }
        return baseResult;
    }

    @Override
    public Employee findEmployeeByUserId(User user) {
        Employee employee = employeeDao.findEmployeeByUserId(user);
        if (employee == null){
            employee = new Employee();
        }
        return employee;
    }


    @Override
    public List findUserList(String userName) {
        return employeeDao.findUserList(userName);
    }

    @Override
    public int countUser(String username) {
        return employeeDao.countUser(username);
    }

    @Transactional
    @Override
    public BaseResult deleteUser(String userName) {
        BaseResult baseResult = new BaseResult();
        try{
            User user = userDao.findUserByUserName(userName);
            //删除用户
            userDao.deleteUser(userName);
            employeeDao.deleteEmployee(user.getUserId());
            baseResult.setFlag(true);
            baseResult.setMsg("删除成功");
        }catch (Exception e){
            baseResult.setFlag(false);
            baseResult.setMsg("删除失败");
        }
        return baseResult;
    }
}
