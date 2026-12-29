package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.UserDao;
import com.yangjiaming.charitable.pojo.User;
import com.yangjiaming.charitable.service.UserService;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.util.ServletUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Service("userService")
public class UserServiceImpl implements UserService {


    @Resource
    private UserDao userDao;

    @Override
    public User login(User user) {
        return userDao.findUserByUserName(user.getUserName());
    }

    @Transactional
    @Override
    public BaseResult insertUser(User user) {
        BaseResult result = new BaseResult();
        try{
            if(!user.getPassword().equals(user.getTruePassword())){
                result.setFlag(false);
                result.setMsg("两次密码不一致");
                return result;
            }
            userDao.insertUser(user);
            result.setFlag(true);
            result.setMsg("注册成功");
        }catch (Exception e){
            e.printStackTrace();
            result.setFlag(true);
            result.setMsg("注册失败");
        }
        return result;
    }

    @Override
    public BaseResult adminLogin(User user) {
        BaseResult baseResult = new BaseResult();
        try{
            User userName = userDao.findUserByUserName(user.getUserName());
            if(userName.getPassword().equals(user.getPassword()) && "1".equals(userName.getIsAdmin())){
                baseResult.setFlag(true);
                baseResult.setMsg("登录成功");
                HttpSession session = ServletUtil.getRequest().getSession();
                session.setAttribute("user",userName);
                userName.setLastLoginTime(new Date());
                updateLoginTime(userName);
            }else if(!"1".equals(userName.getIsAdmin())){
                baseResult.setFlag(false);
                baseResult.setMsg("你不是管理员");
            }else {
                baseResult.setFlag(false);
                baseResult.setMsg("请注册后登录");
            }
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(false);
            baseResult.setMsg("服务器出现异常");
        }
        return baseResult;
    }

    @Override
    public void updateLoginTime(User user) {
        userDao.updateLoginTime(user);
    }

    @Transactional
    @Override
    public BaseResult updatePassword(User user) {
        BaseResult baseResult = new BaseResult();
        try{
            User byUserName = userDao.findUserByUserName(user.getUserName());
            if(byUserName.getPassword().equals(user.getPassword())){
                baseResult.setFlag(false);
                baseResult.setMsg("修改密码不能和原密码相同");
            }else if("".equals(user.getPassword()) || null == user.getPassword()){
                baseResult.setFlag(false);
                baseResult.setMsg("修改密码不能为空");
            }else if (!user.getPassword().equals(user.getTruePassword())){
                baseResult.setFlag(false);
                baseResult.setMsg("确认密码和第一次不同");
            }else {
                userDao.updatePassword(user);
                baseResult.setFlag(true);
                baseResult.setMsg("修改密码成功");
            }
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(false);
            baseResult.setMsg("服务器内部错误");
        }
        return baseResult;
    }


}
