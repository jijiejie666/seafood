package com.seafood.seafood.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class StockOutDTO {
    // 对应前端表格的 prop 属性
    private String orderNo;
    private String seafoodName;
    private String categoryName;

    private BigDecimal outQuantity; // 数据库是 decimal(10,2)
    private String unit;            // 对应 seafood 表的 unit
    private String outType;         // 业务字段，建议在 SQL 中给默认值
    private String handler;         // 对应 sys_user 表的 real_name 或 username

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime; // 对应数据库的 out_time

    private String remark;          // 对应数据库的 destination

    // 查询参数
    private String beginTime;
    private String endTime;
}