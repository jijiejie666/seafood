package com.seafood.seafood.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Damage {
    private Integer damageId;
    private Integer seafoodId;
    private Integer warehouseId; // 仓库ID
    private Double quantity;
    private String reason;
    private Integer userId;
    private LocalDateTime reportTime;
    private Integer status;
}
