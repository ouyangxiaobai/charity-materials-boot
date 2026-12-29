package com.yangjiaming.charitable.dao;

import com.yangjiaming.charitable.pojo.Goods;
import com.yangjiaming.charitable.util.BaseResult;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoodsDao {



    public List findGoodsList(@Param("goodsName") String goodsName);


    public int countGoodsNum(@Param("goodsName") String goodsName);

    int insertGoods(Goods goods);


    int updateGoods(Goods goods);

    int delete(@Param("goodsId") String goodsId);
}
