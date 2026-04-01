package com.seafood.seafood.mapper;

import com.seafood.seafood.dto.UserDTO;
import com.seafood.seafood.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.mybatis.spring.annotation.MapperScan;

import java.util.List;

@Mapper
public interface UserMapper {


    List<UserDTO> selectUserList(User user);


    int updateById(User user);

    int deleteById(Integer id);

    int insertUser(User user);
}
