package com.yangjiaming.charitable.service;

import java.util.Map;

public interface AlipayService {

    /**
     * 生成支付宝支付二维码
     * @param out_trade_no
     * @param total_fee
     * @return
     */
    public Map createNative(String out_trade_no, String total_fee);

    /**
     * 检测支付状态
     * @param out_trade_no
     * @return
     */
    public Map queryPayStatus(String out_trade_no);
}