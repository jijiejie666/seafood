package com.seafood.seafood.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrder {
    private Integer orderId;
    private Integer planId;
    private Integer supplierId;
    private Integer seafoodId;
    private Double quantity;
    private BigDecimal totalAmount;
    private Integer orderStatus;
}
