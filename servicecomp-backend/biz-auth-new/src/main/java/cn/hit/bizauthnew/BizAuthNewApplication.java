package cn.hit.bizauthnew;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@MapperScan({"cn.hit.bizauthnew.mapper"})
@SpringBootApplication
public class BizAuthNewApplication {

    public static void main(String[] args) {
        SpringApplication.run(BizAuthNewApplication.class, args);
    }

}
