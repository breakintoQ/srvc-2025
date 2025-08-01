package cn.hit.bizcustomerrecommendationnew;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@MapperScan({"cn.hit.bizcustomerrecommendationnew.mapper"})
@SpringBootApplication
public class BizCustomerRecommendationApplication {

    public static void main(String[] args) {
        SpringApplication.run(BizCustomerRecommendationApplication.class, args);
    }

}
