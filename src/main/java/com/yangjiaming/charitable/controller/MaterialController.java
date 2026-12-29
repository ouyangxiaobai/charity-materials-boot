package com.yangjiaming.charitable.controller;


import com.yangjiaming.charitable.service.MaterialService;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.util.TableResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/material")
public class MaterialController {

    @Resource
    private MaterialService materialService;


    @GetMapping("/findMaterialList")
    private TableResult findMaterialList(@RequestParam("materialName") String materialName, @RequestParam("materialType") String materialType,@RequestParam("materialStatus") String materialStatus){
        TableResult tableResult = new TableResult();
        tableResult.setRows(materialService.findMaterialList(materialName,materialType,materialStatus));
        tableResult.setTotal(materialService.countMaterialList(materialName,materialType,materialStatus));
        return tableResult;
    }


    @RequestMapping("/updateStatus")
    private BaseResult updateStatus(@RequestParam("materialId") String materialId){
        return materialService.updateStatus(materialId);
    }



}
