package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.MaterialDao;
import com.yangjiaming.charitable.service.MaterialService;
import com.yangjiaming.charitable.util.BaseResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service("materialService")
public class MaterialServiceImpl implements MaterialService {


    @Resource
    private MaterialDao materialDao;

    @Override
    public List findMaterialList(String name, String type,String materialStatus) {
        return materialDao.findMaterialList(name,type,materialStatus);
    }

    @Override
    public int countMaterialList(String name, String type,String materialStatus) {
        return materialDao.countMaterialList(name,type,materialStatus);
    }

    @Override
    public BaseResult updateStatus(String materialId) {
        BaseResult baseResult = new BaseResult();
        try{
            materialDao.updateStatus(materialId);
            baseResult.setFlag(true);
            baseResult.setMsg("捐赠成功");
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setFlag(false);
            baseResult.setMsg("捐赠失败");
        }
        return baseResult;
    }
}
