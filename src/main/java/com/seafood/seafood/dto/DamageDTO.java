package com.seafood.seafood.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DamageDTO {
    private Integer damageId;
    private String seafoodName; // 关联海鲜名称
    private Double quantity;
    private String reason;
    private String reportTime; // 格式化后的时间
    private Integer status;
}
