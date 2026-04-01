package com.seafood.seafood.controller;

import com.seafood.seafood.dto.DamageDTO;
import com.seafood.seafood.entity.Damage;
import com.seafood.seafood.entity.DamageRecord;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.service.DamageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/damage")
public class DamageController {
    @Autowired
    private DamageService damageService;

    // 查询列表
// 查询列表
    @GetMapping("/list")
    public Result<List<DamageDTO>> list(DamageDTO damageDTO) {
        List<DamageDTO> list = damageService.findDamageList(damageDTO);
        return Result.success(list);
    }
    // 新增报损并扣减库存
    @PostMapping("/add")
    public Result add(@RequestBody Damage damage) {
        boolean success = damageService.saveDamage(damage);
        return success ? Result.success("报损成功") : Result.error("操作失败，库存不足");
    }

    // 删除报损记录
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        return damageService.removeById(id) ? Result.success("删除成功") : Result.error("删除失败");
    }

}
