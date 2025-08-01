package cn.hit.bizcustomerordernew;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@MapperScan({"cn.hit.bizcustomerordernew.mapper"})
@SpringBootApplication
public class BizCustomerOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(BizCustomerOrderApplication.class, args);
    }

}
