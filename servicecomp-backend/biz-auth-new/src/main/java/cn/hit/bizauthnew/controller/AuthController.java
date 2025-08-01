package cn.hit.bizauthnew.controller;

import cn.hit.bizauthnew.dto.LoginResponse;
import cn.hit.bizauthnew.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        return authService.login(username, password);
    }

    @PostMapping("/register")
    public void CustomerRegister(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        String nickname = request.get("nickname");
        authService.CustomerRegister(username, password, nickname);
    }

    @PostMapping("/administrator")
    public void AdministratorRegister(
                                      @RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        String nickname = request.get("nickname");
        Long creatorId = Long.parseLong(request.get("creatorId"));


        authService.AdministratorRegister(username, password, nickname, creatorId);
    }

}