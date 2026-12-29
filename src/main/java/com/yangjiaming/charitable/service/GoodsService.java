package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.Goods;
import com.yangjiaming.charitable.util.BaseResult;

import java.util.List;

public interface GoodsService {



    public List findGoodsList(String goodsName);


    public int countGoodsNum(String goodsName);


    BaseResult insertGoods(Goods goods);


    BaseResult updateGoods(Goods goods);

    BaseResult delete(String goodsId);
}
