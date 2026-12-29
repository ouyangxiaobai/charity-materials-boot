package com.yangjiaming.charitable.controller;

import com.yangjiaming.charitable.service.OrderService;
import com.yangjiaming.charitable.util.TableResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/order")
public class OrderController {


    @Resource
    private OrderService orderService;



    @GetMapping("/findOrderList")
    public TableResult findOrderList(@RequestParam("orderCode") String orderCode){
        TableResult tableResult = new TableResult();
        tableResult.setTotal(orderService.countOrderNum(orderCode));
        tableResult.setRows(orderService.findOrderList(orderCode));
        return tableResult;
    }


    @GetMapping("/findOrderGoodsList")
    public TableResult findOrderGoodsList(@RequestParam("orderId") String orderId){
        TableResult tableResult = new TableResult();
        tableResult.setTotal(orderService.countOrderGoodsList(orderId));
        tableResult.setRows(orderService.findOrderGoodsList(orderId));
        return tableResult;
    }


}
