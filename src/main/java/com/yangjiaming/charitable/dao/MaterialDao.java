package com.yangjiaming.charitable.dao;


import com.yangjiaming.charitable.pojo.Material;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterialDao {


    int insertMaterial(Material material);



    List findMaterialList(@Param("materialName") String name,@Param("materialType") String type,@Param("materialStatus") String materialStatus);



    int countMaterialList(@Param("materialName") String name,@Param("materialType") String type,@Param("materialStatus") String materialStatus);

    int updateStatus(@Param("materialId") String materialId);
}
