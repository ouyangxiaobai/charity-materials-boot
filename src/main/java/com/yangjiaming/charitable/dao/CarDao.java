package com.yangjiaming.charitable.dao;

import com.yangjiaming.charitable.pojo.Car;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarDao {


    int insertCar(Car car);

    List findCarList(@Param("userId") String userId,@Param("goodsName") String goodsName);

    int countCarNum(@Param("userId") String userId,@Param("goodsName") String goodsName);

    int deleteOne(@Param("userId") String userId,@Param("goodsId") String goodsId);

    int delete(@Param("userId") String userId);

}
