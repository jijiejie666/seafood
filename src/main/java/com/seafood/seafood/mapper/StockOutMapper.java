package com.seafood.seafood.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seafood.seafood.dto.StockOutDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StockOutMapper {
    Page<StockOutDTO> selectStockOutPage(@Param("page") Page<StockOutDTO> page, @Param("query") StockOutDTO queryDto);
}
