package cn.hit.hellonacos.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RefreshScope
@RestController
public class HelloController {

    @Value("${message:Hello-Fallback}")
    private String message;

    @GetMapping("/hello")
    public String hello() {
        return message + " at " + System.currentTimeMillis();
    }
}