package com.seafood.seafood.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockOut {
    private Integer outId;
    private String orderNo;
    private Integer seafoodId;
    private Integer warehouseId;
    private Integer userId;
    private BigDecimal quantity;
    private LocalDateTime outTime;
    private String destination;
}
