package com.seafood.seafood.service;

import com.seafood.seafood.dto.PurchaseDTO;
import com.seafood.seafood.entity.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderService {

    List<PurchaseDTO> findPurchaseList(PurchaseDTO purchaseDTO);

    boolean savePurchase(PurchaseOrder order);
}
