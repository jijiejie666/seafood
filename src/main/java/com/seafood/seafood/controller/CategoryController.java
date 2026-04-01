package com.seafood.seafood.controller;

import com.seafood.seafood.entity.Category;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    // 获取所有品类列表
    @GetMapping("/list")
    public Result<List<Category>> list() {
        return Result.success(categoryService.list());
    }

    // 新增品类
    @PostMapping("/add")
    public Result<String> add(@RequestBody Category category) {
        return categoryService.save(category) ? Result.success("新增成功") : Result.error("新增失败");
    }

    // 修改品类
    @PutMapping("/update")
    public Result<String> update(@RequestBody Category category) {
        return categoryService.updateById(category) ? Result.success("修改成功") : Result.error("修改失败");
    }

    // 删除品类
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        // 注意：实际开发中应检查该分类下是否有海鲜数据，若有则不允许删除
        return categoryService.removeById(id) ? Result.success("删除成功") : Result.error("删除失败");
    }
}
