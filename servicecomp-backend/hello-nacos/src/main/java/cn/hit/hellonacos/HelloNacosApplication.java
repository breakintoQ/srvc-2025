package cn.hit.hellonacos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class HelloNacosApplication {

    public static void main(String[] args) {
        SpringApplication.run(HelloNacosApplication.class, args);
    }

}
