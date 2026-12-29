package com.yangjiaming.charitable.dao;

import com.yangjiaming.charitable.pojo.Employee;
import com.yangjiaming.charitable.pojo.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeDao {

    /**
     * 修改信息
     * @param employee
     * @return
     */
    int updateEmployee(Employee employee);

    /**
     * 添加信息
     * @param employee
     * @return
     */
    int insertEmployee(Employee employee);


    Employee findEmployeeByUserId(User user);


    List findUserList(@Param("userName") String userName);


    int countUser(@Param("userName")String username);


    int deleteEmployee(@Param("userId")Long userId);
}
