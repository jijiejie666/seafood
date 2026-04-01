package com.seafood.seafood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("damage_record")
public class DamageRecord {
    @TableId(type = IdType.AUTO)
    private Integer damageId;
    private Integer seafoodId;
    private Integer warehouseId;
    private Double quantity; // 对应数据库 decimal
    private String reason;
    private Integer userId;
    private LocalDateTime reportTime;
    private Integer status;

    // 联查显示字段
    @TableField(exist = false)
    private String seafoodName;
    @TableField(exist = false)
    private String userName;
}
