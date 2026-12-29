package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.CarDao;
import com.yangjiaming.charitable.pojo.Car;
import com.yangjiaming.charitable.service.CarService;

import com.yangjiaming.charitable.util.BaseResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service("carService")
public class CarServiceImpl implements CarService {


    @Resource
    private CarDao carDao;

    @Override
    public BaseResult insertCar(Car car) {
        BaseResult baseResult = new BaseResult();
        try{
            carDao.insertCar(car);
            baseResult.setMsg("加入购物车成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("加入购物车失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }

    @Override
    public List findCarList(String userId, String goodsName) {
        return carDao.findCarList(userId,goodsName);
    }

    @Override
    public int countCarNum(String userId, String goodsName) {
        return carDao.countCarNum(userId,goodsName);
    }

    @Override
    public BaseResult deleteOne(String userId, String goodsId) {
        BaseResult baseResult = new BaseResult();
        try{
            carDao.deleteOne(userId,goodsId);
            baseResult.setMsg("删除成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("删除失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }

    @Override
    public BaseResult delete(String userId) {
        BaseResult baseResult = new BaseResult();
        try{
            carDao.delete(userId);
            baseResult.setFlag(true);
            baseResult.setMsg("删除成功");
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("删除失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }
}
