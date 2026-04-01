package com.seafood.seafood.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seafood.seafood.dto.StockOutDTO;

public interface StockOutService {
    Page<StockOutDTO> findPage(Page<StockOutDTO> page, StockOutDTO queryDto);
}
