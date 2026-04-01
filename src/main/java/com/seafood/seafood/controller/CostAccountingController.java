package com.seafood.seafood.controller;

import com.seafood.seafood.dto.CostQueryDTO;
import com.seafood.seafood.entity.CostAccounting;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.service.CostAccountingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cost-accounting")
public class CostAccountingController {

    @Autowired
    private CostAccountingService costAccountingService;

    @GetMapping("/list")
    public Result list(CostQueryDTO query) {
        return Result.success(costAccountingService.getList(query));
    }

    @PostMapping("/add")
    public Result add(@RequestBody CostAccounting cost) {
        return costAccountingService.saveCost(cost) ? Result.success("核算成功") : Result.error("核算失败");
    }

    @PutMapping("/update")
    public Result update(@RequestBody CostAccounting cost) {
        return costAccountingService.updateCost(cost) ? Result.success("修改成功") : Result.error("修改失败");
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        return costAccountingService.deleteCost(id) ? Result.success("删除成功") : Result.error("删除失败");
    }
}