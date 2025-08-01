package cn.hit.bizauthnew.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private Long userId;
    int permissionLevel;
}
