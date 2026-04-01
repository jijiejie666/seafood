package com.seafood.seafood.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seafood.seafood.dto.UserDTO;
import com.seafood.seafood.entity.Result;
import com.seafood.seafood.entity.User;
import com.seafood.seafood.entity.sys_user;
import com.seafood.seafood.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@CrossOrigin //  必须保留，解决前端连不上的问题
public class UserController {

    @Autowired
    private UserService userService; //

    @GetMapping("/list")
    public Result list(User user) {
        List<UserDTO> list = userService.findUserList(user);
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        // 设置默认初始密码 123456 (生产环境建议加密)
        user.setPassword("123456");
        boolean success = userService.save(user);
        return success ? Result.success("新增员工成功") : Result.error("新增失败");
    }

    @PutMapping("/update")
    public Result update(@RequestBody User user) {
        // 更新员工信息，不通过此接口改密码
        boolean success = userService.updateById(user);
        return success ? Result.success("修改成功") : Result.error("修改失败");
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        boolean success = userService.removeById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }

}