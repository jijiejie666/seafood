package com.seafood.seafood.service;

import com.seafood.seafood.dto.CostQueryDTO;
import com.seafood.seafood.entity.CostAccounting;

public interface CostAccountingService {
    Object getList(CostQueryDTO query);

    boolean saveCost(CostAccounting cost);

    boolean updateCost(CostAccounting cost);

    boolean deleteCost(Integer id);
}
