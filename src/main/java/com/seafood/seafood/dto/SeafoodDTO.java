package com.seafood.seafood.dto;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class SeafoodDTO {
    private Integer seafoodId;
    private String name;
    private String unit;
    private String spec;
    private BigDecimal purchasePrice;
    private BigDecimal salePrice;
    private Integer stockUpper;
    private Integer stockLower;

    // 关联字段：从 category 表查询得来
    private Integer categoryId;
    private String categoryName;

    // 关联字段：从 storage_condition 表查询得来
    private String conditionName;
}
