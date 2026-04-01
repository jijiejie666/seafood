package com.seafood.seafood.controller;

import com.seafood.seafood.dto.SeafoodDTO;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.service.SeafoodService;
import com.seafood.seafood.service.StockOutService; // 假设你有出库记录服务
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seafood")
public class SeafoodController {

    @Autowired
    private SeafoodService seafoodService;

    /**
     * 1. 获取海鲜列表 (支持名称/分类查询)
     * 对应前端: seafoodApi.getList(params)
     */
    @GetMapping("/list")
    public Result<List<SeafoodDTO>> getList(SeafoodDTO seafoodDTO) {
        // 调用 Service 层的多表联查方法（含 categoryName）
        List<SeafoodDTO> list = seafoodService.findSeafoodList(seafoodDTO);
        return Result.success(list);
    }

    /**
     * 2. 新增海鲜入库
     * 对应前端: seafoodApi.save(form)
     */
    @PostMapping("/add")
    public Result<String> addSeafood(@RequestBody SeafoodDTO seafoodDTO) {
        // MyBatis-Plus 自动处理实体转换或直接保存 DTO
        boolean saved = seafoodService.save(seafoodDTO);
        if (saved) {
            return Result.success("新增成功");
        } else {
            return Result.error("新增失败");
        }
    }

    /**
     * 3. 修改海鲜信息 [修复你之前的报错点]
     * 对应前端: seafoodApi.update(form) - 请求方式必须为 PUT
     */
    @PutMapping("/update")
    public Result<String> updateSeafood(@RequestBody SeafoodDTO seafoodDTO) {
        boolean success = seafoodService.updateById(seafoodDTO);
        return success ? Result.success("修改成功") : Result.error("修改失败");
    }

    /**
     * 4. 删除海鲜品种
     * 对应前端: seafoodApi.deleteById(id) - 请求方式为 DELETE
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteSeafood(@PathVariable Integer id) {
        // 调用 service 执行删除
        boolean success = seafoodService.removeById(id);

        if (success) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败，记录可能不存在");
        }
    }
}