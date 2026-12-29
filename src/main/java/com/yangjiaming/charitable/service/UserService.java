package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.User;
import com.yangjiaming.charitable.util.BaseResult;

import java.util.List;

public interface UserService {





    public User login(User user);


    BaseResult insertUser(User user);

    BaseResult adminLogin(User user);


    void updateLoginTime(User user);

    BaseResult updatePassword(User user);
}
