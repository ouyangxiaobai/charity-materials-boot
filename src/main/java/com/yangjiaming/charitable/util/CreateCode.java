package com.yangjiaming.charitable.util;


import java.text.SimpleDateFormat;
import java.util.Date;

public class CreateCode {

    public static String code(){
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        return sdf.format(date);
    }
}
