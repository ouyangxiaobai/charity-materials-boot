package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.OrderDao;
import com.yangjiaming.charitable.pojo.Goods;
import com.yangjiaming.charitable.pojo.Order;
import com.yangjiaming.charitable.service.OrderService;
import com.yangjiaming.charitable.util.BaseResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("orderService")
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderDao orderDao;

    @Override
    public BaseResult insertOrder(Order order, Goods goods) {
        BaseResult baseResult = new BaseResult();
        try{
            orderDao.insertOrder(order);
            //新增关系表
            Map map =new HashMap();
            map.put("goodsId",goods.getGoodsId());
            map.put("orderId",order.getOrderId());
            map.put("goodsNumber",goods.getGoodsNumber());
            map.put("goodsPrice",goods.getGoodsPrice());
            orderDao.insertOrderGoods(map);
            baseResult.setMsg("购买成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("购买失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }

    @Override
    public List findOrderList(String orderCode) {
        return orderDao.findOrderList(orderCode);
    }

    @Override
    public int countOrderNum(String orderCode) {
        return orderDao.countOrderNum(orderCode);
    }

    @Override
    public BaseResult updateOrder(Order order) {
        BaseResult baseResult = new BaseResult();
        try{
            orderDao.updateOrder(order);
            baseResult.setMsg("修改成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("修改失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }

    @Override
    public BaseResult delete(String orderId) {
        BaseResult baseResult = new BaseResult();
        try{
            orderDao.delete(orderId);
            baseResult.setMsg("删除成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(false);
            baseResult.setMsg("删除失败");
        }
        return baseResult;
    }

    @Override
    public List findOrderGoodsList(String orderId) {
        return orderDao.findOrderGoodsList(orderId);
    }

    @Override
    public int countOrderGoodsList(String orderId) {
        return orderDao.countOrderGoodsList(orderId);
    }
}
