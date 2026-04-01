package com.seafood.seafood.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Integer userId;
    private String username;
    private String realName;
    private String phone;
    private String role;
    private Integer status;
}