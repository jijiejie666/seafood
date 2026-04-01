package com.seafood.seafood.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seafood.seafood.dto.StockOutDTO;
import com.seafood.seafood.mapper.StockOutMapper;
import com.seafood.seafood.service.StockOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StockOutServiceImpl implements StockOutService {
    @Autowired
    private StockOutMapper stockOutMapper;
    @Override
    public Page<StockOutDTO> findPage(Page<StockOutDTO> page, StockOutDTO queryDto) {
        return stockOutMapper.selectStockOutPage(page, queryDto);
    }
}
