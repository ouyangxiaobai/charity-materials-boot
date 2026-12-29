package com.yangjiaming.charitable.controller;



import com.yangjiaming.charitable.service.AlipayService;
import com.yangjiaming.charitable.util.IdWorker;
import com.yangjiaming.charitable.util.Result;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/pay")
public class AlipayController {


    @Resource
    private AlipayService alipayService;


    @RequestMapping("/createNative")
    public Map createNative(@RequestParam("totalFree") String totalFree) {
        IdWorker idWorker = new IdWorker();
        String out_trade_no = idWorker.nextId() + "";
        return alipayService.createNative(out_trade_no, totalFree);
    }


    @RequestMapping("/queryPayStatus")
    public Result queryPayStatus(@RequestParam("outTradeNo") String outTradeNo) {
        int x = 0;
        while (x++ < 100) {
            Map payStatus = alipayService.queryPayStatus(outTradeNo);
            if ("TRADE_SUCCESS".equals(payStatus.get("stade_status"))) return new Result(true, "支付成功");
            else if ("TRADE_CLOSED".equals(payStatus.get("stade_status"))) return new Result(false, "未付款交易超时关闭，或支付完成后全额退款");
            else if ("TRADE_FINISHED".equals(payStatus.get("stade_status"))) return new Result(true, "交易结束，不可退款");
            else System.out.println("未付款");
            //等待3秒
            try{
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return new Result(false, "二维码超时");
    }
}
