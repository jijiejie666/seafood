package com.seafood.seafood.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seafood.seafood.dto.PurchaseDTO;
import com.seafood.seafood.entity.PurchaseOrder;
import com.seafood.seafood.mapper.PurchaseOrderMapper;
import com.seafood.seafood.mapper.SeafoodMapper;
import com.seafood.seafood.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {
    @Autowired
    private PurchaseOrderMapper purchaseMapper;

    @Autowired
    private SeafoodMapper seafoodMapper;
    @Override
    public List<PurchaseDTO> findPurchaseList(PurchaseDTO purchaseDTO) {cd
        return purchaseMapper.selectPurchaseList(purchaseDTO);
    }

    @Override
    public boolean savePurchase(PurchaseOrder order) {
        // 1. 保存采购订单记录
        int rows = purchaseMapper.insert(order);

        if (rows > 0) {
            // 2. 增加海鲜表对应的库存 (调用你在 MyBatis 中实现的 addStock)
            int updateRows = seafoodMapper.addStock(order.getSeafoodId(), order.getQuantity());
            return updateRows > 0;
        }
        return false;
    }
}