package com.yangjiaming.charitable.service.impl;

import com.yangjiaming.charitable.dao.DonationApplicationDao;
import com.yangjiaming.charitable.dao.MaterialDao;
import com.yangjiaming.charitable.pojo.Donation;
import com.yangjiaming.charitable.pojo.Material;
import com.yangjiaming.charitable.service.DonationApplicationService;
import com.yangjiaming.charitable.util.BaseResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;


@Service("donationApplicationService")
public class DonationApplicationImpl implements DonationApplicationService {

    @Resource
    private DonationApplicationDao donationApplicationDao;

    @Resource
    private MaterialDao materialDao;

    @Transactional
    @Override
    public BaseResult insert(Donation donation) {
        BaseResult baseResult = new BaseResult();
        try{
            donationApplicationDao.insertApplication(donation);
            baseResult.setMsg("申请成功");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("服务器异常");
            baseResult.setFlag(false);
        }
        return baseResult;
    }

    @Override
    public List findAllDonations(String name, String status) {
        return donationApplicationDao.findAllDonations(name,status);
    }

    @Override
    public int countAllDonations(String name, String status) {
        return donationApplicationDao.countAllDonations(name,status);
    }

    @Override
    public BaseResult updateApplicationStatus(Donation donation) {
        BaseResult baseResult = new BaseResult();
        try{
            donationApplicationDao.updateApplicationStatus(donation);
            if("1".equals(donation.getApplicationStatus())){
                Material material = new Material();
                material.setDonationId(donation.getDonationId());
                material.setMaterialName(donation.getApplicationGoodsName());
                material.setMaterialTime(new Date());
                if("衣物".equals(donation.getApplicationType())){
                    material.setMaterialType("0");
                }else if("食物".equals(donation.getApplicationType())){
                    material.setMaterialType("1");
                }else if("学习用品".equals(donation.getApplicationType())){
                    material.setMaterialType("2");
                }else if("其他".equals(donation.getApplicationType())){
                    material.setMaterialType("3");
                }
                material.setMaterialStatus("0");
                materialDao.insertMaterial(material);
            }
            baseResult.setMsg("审批完成");
            baseResult.setFlag(true);
        }catch (Exception e){
            e.printStackTrace();
            baseResult.setMsg("服务器异常");
            baseResult.setFlag(false);
        }
        return baseResult;
    }
}
