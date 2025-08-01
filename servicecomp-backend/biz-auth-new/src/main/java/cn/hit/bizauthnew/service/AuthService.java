package cn.hit.bizauthnew.service;

import cn.hit.bizauthnew.dto.LoginResponse;
import cn.hit.bizauthnew.entity.Administrator;
import cn.hit.bizauthnew.entity.Customer;
import cn.hit.bizauthnew.entity.User;
import cn.hit.bizauthnew.mapper.AuthMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthMapper userMapper;

    public LoginResponse login(String username, String password) {
        User user = userMapper.findByUsername(username);
        // 简化密码验证（不安全，仅为演示）
        if (user == null || !password.equals(user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        LoginResponse response = new LoginResponse();
        System.out.println(user.getUsername());
        System.out.println(user.getPermissionLevel());
        response.setPermissionLevel(user.getPermissionLevel());
        response.setUserId(user.getId());
        return response;
    }

    public void CustomerRegister(String username, String password, String nickname) {
        if (userMapper.findByUsername(username) != null) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        Customer customer = new Customer();

        user.setUsername(username);
        user.setPassword(password);  // 直接保存明文密码（不安全）
        user.setNickname(nickname);
        user.setPermissionLevel(0);
        userMapper.insertUser(user);
        customer.setUserId(user.getId());
        userMapper.insertCustomer(customer);
    }

    public void AdministratorRegister(String username, String password, String nickname, Long creatorId) {
        if (userMapper.findByUsername(username) != null) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);  // 直接保存明文密码（不安全）
        user.setNickname(nickname);
        user.setPermissionLevel(1);
        userMapper.insertUser(user);

        Administrator administrator = new Administrator();
        administrator.setUserId(user.getId());
        administrator.setCreatorId(creatorId);
        userMapper.insertAdministrator(administrator);
    }
}
