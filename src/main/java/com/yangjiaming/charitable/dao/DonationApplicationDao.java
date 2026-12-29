package com.yangjiaming.charitable.dao;


import com.yangjiaming.charitable.pojo.Donation;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonationApplicationDao {



    int insertApplication(Donation donation);



    List findAllDonations(@Param("applicationName") String applicationName, @Param("applicationStatus") String applicationStatus);


    int countAllDonations(@Param("applicationName") String applicationName, @Param("applicationStatus") String applicationStatus);


    int updateApplicationStatus(Donation donation);
}
