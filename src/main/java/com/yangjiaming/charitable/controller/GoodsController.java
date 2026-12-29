package com.yangjiaming.charitable.controller;

import com.yangjiaming.charitable.pojo.Car;
import com.yangjiaming.charitable.pojo.Goods;
import com.yangjiaming.charitable.pojo.Order;
import com.yangjiaming.charitable.pojo.User;
import com.yangjiaming.charitable.service.CarService;
import com.yangjiaming.charitable.service.GoodsService;
import com.yangjiaming.charitable.service.OrderService;
import com.yangjiaming.charitable.util.*;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/goods")
public class GoodsController {



    @Resource
    private GoodsService goodsService;

    @Resource
    private CarService carService;

    @Resource
    private OrderService orderService;


    @GetMapping("/findGoodsList")
    public TableResult findGoodsList(@RequestParam("goodsName") String goodsName){
        TableResult tableResult = new TableResult();
        tableResult.setTotal(goodsService.countGoodsNum(goodsName));
        tableResult.setRows(goodsService.findGoodsList(goodsName));
        return tableResult;
    }


    @PostMapping("/add")
    public BaseResult add(@RequestBody Goods goods){
        return goodsService.insertGoods(goods);
    }

    @PostMapping("/update")
    public BaseResult update(@RequestBody Goods goods){
        return goodsService.updateGoods(goods);
    }


    @GetMapping("delete")
    public BaseResult delete(@RequestParam("goodsId") String goodsId){
        return goodsService.delete(goodsId);
    }

    @PostMapping("/addCar")
    public BaseResult addCar(@RequestBody Goods goods){
        User user = (User) ServletUtil.getRequest().getSession().getAttribute("user");
        Car car = new Car();
        car.setUserId(user.getUserId());
        car.setGoodsId(goods.getGoodsId());
        car.setGoodsName(goods.getGoodsName());
        car.setGoodsNumber(goods.getGoodsNumber());
        car.setGoodsPrice(goods.getGoodsPrice());
        return carService.insertCar(car);
    }



    @PostMapping("/buy")
    public BaseResult buy(@RequestBody Goods goods){
        User user = (User) ServletUtil.getRequest().getSession().getAttribute("user");
        Order order = new Order();
        order.setOrderCode(CreateCode.code());
        order.setOrderName(user.getUserName());
        order.setOrderPrice(goods.getGoodsPrice() * goods.getGoodsNumber());
        order.setOrderTime(new Date());
        if("123321".equals(goods.getIsOnlineBuy())){//货到付款
            order.setPayStatus("0");
        }else {//已支付
            order.setPayStatus("1");
        }
        order.setGoodsId(goods.getGoodsId());
        if("yes".equals(goods.getIsCar())){//如果是购物车
            deleteOne(goods.getGoodsId() + "");
        }
        //添加订单
        return orderService.insertOrder(order,goods);
    }

    @GetMapping("/deleteOne")
    public BaseResult deleteOne(@RequestParam("goodsId") String goodsId){
        User user = (User) ServletUtil.getRequest().getSession().getAttribute("user");
        return carService.deleteOne(String.valueOf(user.getUserId()),goodsId);
    }

    @RequestMapping("/upload")
    public Result uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        Result result = new Result();
        // 文件名
        String fileName = file.getOriginalFilename();
        // 在file文件夹中创建名为fileName的文件
        assert fileName != null;
        int split = fileName.lastIndexOf(".");
        // 文件后缀，用于判断上传的文件是否是合法的
        String suffix = fileName.substring(split+1,fileName.length());
        //判断文件类型，因为我这边是图片，所以只设置三种合法格式
        String url = "";
        String showUrl = "";
        if("jpg".equals(suffix) || "jpeg".equals(suffix) || "png".equals(suffix)) {
            // 正确的类型，保存文件
            try {
                String path1=ResourceUtils.getURL("classpath:").getPath();
                String s = path1.replaceAll("%20", " ");
                String decode = URLDecoder.decode(s, "utf-8");
                System.out.println(decode);

                File path = new File(decode);
                File upload = new File(path.getAbsolutePath(), "static/goodsImg");
                if(!upload.exists()) {
                    upload.mkdirs();
                }
                String newName = System.currentTimeMillis() + "."+suffix;
                File savedFile = new File(upload + "/" + newName);
                file.transferTo(savedFile);
                url = savedFile.getAbsolutePath();
                System.out.println("图片上传完毕，存储地址为："+ url);
                showUrl = "goodsImg/" + newName;
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }else {
            //错误的类型，返回错误提示
        }

        File savedFile;
        result.setMessage(showUrl);
        result.setSuccess(true);
        return result;
    }

    @GetMapping("/findCarList")
    public TableResult findCarList(@RequestParam("goodsName") String goodsName){
        User user = (User) ServletUtil.getRequest().getSession().getAttribute("user");
        TableResult tableResult = new TableResult();
        tableResult.setTotal(carService.countCarNum(String.valueOf(user.getUserId()),goodsName));
        tableResult.setRows(carService.findCarList(String.valueOf(user.getUserId()),goodsName));
        return tableResult;
    }

    @PostMapping("/carBuy")
    public BaseResult carBuy(@RequestBody Goods goods){
        User user = (User) ServletUtil.getRequest().getSession().getAttribute("user");
        //添加订单
        Order order = new Order();
        order.setOrderTime(new Date());
        order.setOrderCode(CreateCode.code());
        order.setOrderPrice(goods.getGoodsPrice() * goods.getGoodsNumber());
        order.setOrderName(user.getUserName());
        order.setPayStatus("1");
        order.setGoodsId(goods.getGoodsId());

        //删除购物车信息
        carService.deleteOne(String.valueOf(user.getUserId()),String.valueOf(goods.getGoodsId()));
        return orderService.insertOrder(order,goods);
    }
}
