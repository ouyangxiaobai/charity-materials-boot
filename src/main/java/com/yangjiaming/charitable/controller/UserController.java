package com.yangjiaming.charitable.controller;


import com.yangjiaming.charitable.pojo.User;
import com.yangjiaming.charitable.service.UserService;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.util.TableResult;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Date;

@RestController
@RequestMapping("/user")
public class UserController {


    @Resource
    private UserService userService;


    @RequestMapping("/login")
    public BaseResult login(@RequestBody User user, HttpServletRequest request){
        BaseResult baseResult = new BaseResult();
        try{
            User userName = userService.login(user);
            if(userName.getPassword().equals(user.getPassword())){
                baseResult.setFlag(true);
                baseResult.setMsg("登录成功");
                HttpSession session = request.getSession();
                session.setAttribute("user",userName);
                userName.setLastLoginTime(new Date());
                userService.updateLoginTime(userName);
            }else {
                baseResult.setFlag(false);
                baseResult.setMsg("密码错误或你还未注册");
            }
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(false);
            baseResult.setMsg("服务器出现异常");
        }
        return baseResult;
    }



    @RequestMapping("/register")
    public BaseResult register(@RequestBody User user){
        return userService.insertUser(user);
    }


    @RequestMapping("/adminLogin")
    public BaseResult adminLogin(@RequestBody User user){
        return userService.adminLogin(user);
    }



    @PostMapping("/updatePassword")
    public BaseResult updatePassword(@RequestBody User user){
        return userService.updatePassword(user);
    }


    @GetMapping("/getLoginUser")
    public User getLoginUser(HttpServletRequest request){
        User user = (User) request.getSession().getAttribute("user");
        return user;
    }


    @GetMapping("/loginOut")
    public BaseResult loginOut(HttpServletRequest request){
        request.getSession().removeAttribute("user");
        BaseResult baseResult = new BaseResult();
        baseResult.setFlag(true);
        baseResult.setMsg("退出成功");
        return baseResult;
    }
}
