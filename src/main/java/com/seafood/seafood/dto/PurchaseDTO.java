package com.seafood.seafood.dto;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class PurchaseDTO {
    private Integer orderId;
    private String planTitle;   // 关联计划表查询
    private String seafoodName; // 关联海鲜表查询
    private Double quantity;
    private BigDecimal totalAmount;
    private Integer orderStatus;
}
