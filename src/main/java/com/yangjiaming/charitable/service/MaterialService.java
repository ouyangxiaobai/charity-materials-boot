package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.Material;
import com.yangjiaming.charitable.util.BaseResult;

import java.util.List;

public interface MaterialService {




    List findMaterialList(String name,String type,String materialStatus);



    int countMaterialList(String name,String type,String materialStatus);


    BaseResult updateStatus(String materialId);
}
