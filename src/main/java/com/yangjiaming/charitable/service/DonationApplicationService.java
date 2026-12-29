package com.yangjiaming.charitable.service;

import com.yangjiaming.charitable.pojo.Donation;
import com.yangjiaming.charitable.util.BaseResult;

import java.util.List;

public interface DonationApplicationService {


    BaseResult insert(Donation donation);



    List findAllDonations(String name,String status);


    int countAllDonations(String name,String status);

    BaseResult updateApplicationStatus(Donation donation);
}
