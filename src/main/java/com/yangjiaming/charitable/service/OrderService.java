package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.Goods;
import com.yangjiaming.charitable.pojo.Order;
import com.yangjiaming.charitable.util.BaseResult;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderService {



    BaseResult insertOrder(Order order, Goods goods);

    List findOrderList(String orderCode);


    int countOrderNum(String orderCode);

    BaseResult updateOrder(Order order);

    BaseResult delete(String orderId);


    List findOrderGoodsList(String orderId);


    int countOrderGoodsList(String orderId);

}
