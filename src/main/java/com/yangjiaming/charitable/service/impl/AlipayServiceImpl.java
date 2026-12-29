package com.yangjiaming.charitable.service.impl;


import com.alibaba.fastjson.JSON;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.request.AlipayTradePrecreateRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradePrecreateResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.yangjiaming.charitable.service.AlipayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
public class AlipayServiceImpl implements AlipayService {


    @Autowired
    private AlipayClient alipayClient;

    @Override
    public Map createNative(String out_trade_no, String total_fee) {
        AlipayTradePrecreateRequest precreateRequest = new AlipayTradePrecreateRequest();
        Map trade = new HashMap();
        trade.put("out_trade_no", out_trade_no);
        trade.put("total_amount", Double.parseDouble(total_fee));//因数据库中是使用bigint存储的,单位是分
        trade.put("subject", "优乐选开心购物");
        trade.put("store_id", "xa_001");
        trade.put("timeout_express", "90m");
        precreateRequest.setBizContent(JSON.toJSONString(trade));
        try {
            AlipayTradePrecreateResponse precreateResponse = alipayClient.execute(precreateRequest);
            String code = precreateResponse.getCode();//状态码
            System.out.println(code);
            if (code.equals("10000")) {
                trade.put("qrcode", precreateResponse.getQrCode());//二维码
            } else {
                throw new RuntimeException("预下单请求失败");
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        return trade;
    }

    @Override
    public Map queryPayStatus(String out_trade_no) {
        Map trade = new HashMap();
        AlipayTradeQueryRequest alipayTradeQueryRequest = new AlipayTradeQueryRequest();
        trade.put("out_trade_no", out_trade_no);//订单号
        trade.put("trade_no", "");//流水
        alipayTradeQueryRequest.setBizContent(JSON.toJSONString(trade));
        try {
            AlipayTradeQueryResponse alipayTradeQueryResponse = alipayClient.execute(alipayTradeQueryRequest);
            String code = alipayTradeQueryResponse.getCode();
            if ("10000".equals(code)) {
                trade.put("trade_no", alipayTradeQueryResponse.getTradeNo());
                trade.put("stade_status", alipayTradeQueryResponse.getTradeStatus());
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        return trade;
    }
}