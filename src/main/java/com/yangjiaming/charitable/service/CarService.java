package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.Car;
import com.yangjiaming.charitable.util.BaseResult;


import java.util.List;

public interface CarService {


    BaseResult insertCar(Car car);

    List findCarList( String userId, String goodsName);

    int countCarNum(String userId, String goodsName);

    BaseResult deleteOne( String userId,String goodsId);

    BaseResult delete(String userId);
}
