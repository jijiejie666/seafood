package com.seafood.seafood.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seafood.seafood.dto.LoginDTO;
import com.seafood.seafood.dto.UserDTO;
import com.seafood.seafood.entity.User;
import com.seafood.seafood.entity.sys_user;

import java.util.List;

public interface UserService{

    List<UserDTO> findUserList(User user);

    boolean save(User user);

    boolean updateById(User user);

    boolean removeById(Integer id);
}
