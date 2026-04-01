package com.seafood.seafood.service.impl;

import com.seafood.seafood.dto.CostQueryDTO;
import com.seafood.seafood.entity.CostAccounting;
import com.seafood.seafood.mapper.CostAccountingMapper;
import com.seafood.seafood.service.CostAccountingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CostAccountingServiceImpl implements CostAccountingService {
    @Autowired
    private CostAccountingMapper costMapper;
    @Override
    public Object getList(CostQueryDTO query) {
        return costMapper.selectCostList(query);
    }

    @Override
    public boolean saveCost(CostAccounting cost) {
        cost.setUpdateTime(LocalDateTime.now());
        return costMapper.insert(cost) > 0;
    }

    @Override
    public boolean updateCost(CostAccounting cost) {
        cost.setUpdateTime(LocalDateTime.now());
        return costMapper.updateById(cost) > 0;
    }

    @Override
    public boolean deleteCost(Integer id) {
        return costMapper.deleteById(id) > 0;
    }
}
