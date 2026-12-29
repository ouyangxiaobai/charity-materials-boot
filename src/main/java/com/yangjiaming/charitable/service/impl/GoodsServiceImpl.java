package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.GoodsDao;
import com.yangjiaming.charitable.pojo.Goods;
import com.yangjiaming.charitable.service.GoodsService;
import com.yangjiaming.charitable.util.BaseResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service("goodsService")
public class GoodsServiceImpl implements GoodsService {



    @Resource
    private GoodsDao goodsDao;

    @Override
    public List findGoodsList(String goodsName) {
        return goodsDao.findGoodsList(goodsName);
    }

    @Override
    public int countGoodsNum(String goodsName) {
        return goodsDao.countGoodsNum(goodsName);
    }

    @Transactional
    @Override
    public BaseResult insertGoods(Goods goods) {
        BaseResult baseResult = new BaseResult();
        try{
            goodsDao.insertGoods(goods);
            baseResult.setMsg("新增成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("新增失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }

    @Transactional
    @Override
    public BaseResult updateGoods(Goods goods) {
        BaseResult baseResult = new BaseResult();
        try{
            goodsDao.updateGoods(goods);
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
    public BaseResult delete(String goodsId) {
        BaseResult baseResult = new BaseResult();
        try{
            goodsDao.delete(goodsId);
            baseResult.setMsg("删除成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("删除失败");
            baseResult.setFlag(false);
        }
        return baseResult;
    }
}
