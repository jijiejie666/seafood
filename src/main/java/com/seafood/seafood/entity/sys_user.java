package com.seafood.seafood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("sys_user") // 对应数据库表名
public class sys_user {

    @TableId(value = "user_id", type = IdType.AUTO) // 👈 核心修复：告诉它主键叫 user_id
    private Integer userId;

    private String username;

    private String password;

    private String realName; // 对应数据库 real_name

    private String phone;

    private String role;

    private Integer status;

    private LocalDateTime createTime; // 对应数据库 create_time
}