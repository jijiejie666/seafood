package com.seafood.seafood.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer userId;
    private String username;
    private String password; // 数据库存储密文
    private String realName;
    private String phone;
    private String role;     // admin, warehouse, purchaser
    private Integer status;  // 1-启用, 0-禁用
}
