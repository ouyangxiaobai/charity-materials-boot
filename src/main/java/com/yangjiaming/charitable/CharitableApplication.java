package com.yangjiaming.charitable;

import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayMobilePublicMultiMediaClient;
import com.alipay.api.DefaultAlipayClient;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@MapperScan("com.yangjiaming.charitable.dao")
public class CharitableApplication {

    public static void main(String[] args) {
        SpringApplication.run(CharitableApplication.class, args);
    }




    @Bean
    public AlipayClient getAlipayClient(){
        AlipayClient alipayClient = new DefaultAlipayClient(System.getenv("PAY_SANDBOX_URL"),System.getenv("PAY_APP_ID"),System.getenv("PAY_PRIVATE_KEY"),"json","UTF-8",System.getenv("PAY_PUBLIC_KEY"),"RSA2");
        return alipayClient;
    }
}
