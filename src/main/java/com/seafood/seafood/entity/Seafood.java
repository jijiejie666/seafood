package com.seafood.seafood.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seafood {
    private Integer seafoodId;
    private Integer categoryId;
    private Integer conditionId;
    private String name;
    private String unit;
    private String spec;
    private BigDecimal purchasePrice;
    private BigDecimal salePrice;
    private Integer stockUpper;
    private Integer stockLower;
}
