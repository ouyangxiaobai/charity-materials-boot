package com.yangjiaming.charitable.dao;


import com.yangjiaming.charitable.pojo.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDao {


    public User findUserByUserName(@Param("userName") String userName);


    int insertUser(User user);

    int updateLoginTime(User user);

    int deleteUser(@Param("userName")String username);

    int updatePassword(User user);
}
