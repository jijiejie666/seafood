package com.seafood.seafood.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CostAccounting {
    private Integer accountingId;
    private Integer seafoodId;
    private String period; // 核算期间，如 "2024-03"
    private BigDecimal totalPurchaseCost;
    private BigDecimal totalDamageLoss;
    private BigDecimal avgCost;
    private LocalDateTime updateTime;
}
