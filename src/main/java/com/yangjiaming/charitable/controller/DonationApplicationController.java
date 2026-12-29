package com.yangjiaming.charitable.controller;


import com.yangjiaming.charitable.pojo.Donation;
import com.yangjiaming.charitable.service.DonationApplicationService;
import com.yangjiaming.charitable.util.BaseResult;
import com.yangjiaming.charitable.util.TableResult;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/donation")
public class DonationApplicationController {


    @Resource
    private DonationApplicationService donationApplicationService;


    @PostMapping(value="/application")
    public BaseResult applicationDonation(@RequestBody Donation donation){
        System.out.println(donation);
        return donationApplicationService.insert(donation);
    }



    @GetMapping("/findDonationsList")
    public TableResult findDonationsList(@RequestParam("applicationName") String applicationName,@RequestParam("applicationStatus") String applicationStatus){
        TableResult tableResult = new TableResult();
        tableResult.setTotal(donationApplicationService.countAllDonations(applicationName,applicationStatus));
        tableResult.setRows(donationApplicationService.findAllDonations(applicationName,applicationStatus));
        return tableResult;
    }

    @PostMapping("/pass")
    public BaseResult pass(@RequestBody Donation donation){
        donation.setApplicationStatus("1");
        return donationApplicationService.updateApplicationStatus(donation);
    }

    @PostMapping("/noPass")
    public BaseResult noPass(@RequestBody Donation donation){
        donation.setApplicationStatus("2");
        return donationApplicationService.updateApplicationStatus(donation);
    }
}
