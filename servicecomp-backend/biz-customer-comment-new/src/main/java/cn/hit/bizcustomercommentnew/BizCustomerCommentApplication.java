package cn.hit.bizcustomercommentnew;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@MapperScan({"cn.hit.bizcustomercommentnew.mapper"})
@SpringBootApplication
public class BizCustomerCommentApplication {

    public static void main(String[] args) {
        SpringApplication.run(BizCustomerCommentApplication.class, args);
    }

}
