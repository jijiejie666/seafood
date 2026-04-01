package com.seafood.seafood.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seafood.seafood.dto.StockOutDTO;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.service.StockOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock/out/")
public class StockOutController {
    @Autowired
    private StockOutService stockOutService;

    @GetMapping("/list")
    public Result<Page<StockOutDTO>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            StockOutDTO queryDto) {
        Page<StockOutDTO> page = new Page<>(pageNum, pageSize);
        return Result.success(stockOutService.findPage(page, queryDto));
    }
}
