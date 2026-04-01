package com.seafood.seafood.controller;

import com.seafood.seafood.dto.PurchaseDTO;
import com.seafood.seafood.entity.PurchaseOrder;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase")
public class PurchaseOrderController {
    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @GetMapping("/list")
    public Result list(PurchaseDTO purchaseDTO) {
        List<PurchaseDTO> list = purchaseOrderService.findPurchaseList(purchaseDTO);
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result add(@RequestBody PurchaseOrder order) {
        // 采购入库：记录订单并增加海鲜库存
        boolean success = purchaseOrderService.savePurchase(order);
        return success ? Result.success("采购入库成功") : Result.error("入库操作失败");
    }
}
