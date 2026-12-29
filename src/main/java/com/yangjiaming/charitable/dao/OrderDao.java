package com.yangjiaming.charitable.dao;

import com.yangjiaming.charitable.pojo.Order;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface OrderDao {


    int insertOrder(Order order);

    List findOrderList(@Param("orderCode")String orderCode);


    int countOrderNum(@Param("orderCode")String orderCode);

    int updateOrder(Order order);

    int delete(@Param("orderId")String orderId);



    List findOrderGoodsList(@Param("orderId")String orderId);


    int countOrderGoodsList(@Param("orderId")String orderId);

    int insertOrderGoods(Map map);
}
