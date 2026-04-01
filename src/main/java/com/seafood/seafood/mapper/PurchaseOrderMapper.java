package com.seafood.seafood.mapper;

import com.seafood.seafood.dto.PurchaseDTO;
import com.seafood.seafood.entity.PurchaseOrder;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PurchaseOrderMapper {
    List<PurchaseDTO> selectPurchaseList(PurchaseDTO purchaseDTO);

    int insert(PurchaseOrder order);
}
