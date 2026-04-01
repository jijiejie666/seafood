
package com.seafood.seafood.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seafood.seafood.dto.LoginDTO;
import com.seafood.seafood.dto.UserDTO;
import com.seafood.seafood.entity.User;
import com.seafood.seafood.entity.sys_user;
import com.seafood.seafood.mapper.UserMapper;
import com.seafood.seafood.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public List<UserDTO> findUserList(User user) {
        return userMapper.selectUserList(user);
    }

    @Override
    public boolean save(User user) {
        return userMapper.insertUser(user) > 0;
    }

    @Override
    public boolean updateById(User user) {
        return userMapper.updateById(user) > 0;
    }

    @Override
    public boolean removeById(Integer id) {
        return userMapper.deleteById(id) > 0;
    }
}
