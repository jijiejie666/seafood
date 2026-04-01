package com.seafood.seafood.mapper;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.seafood.seafood.dto.SeafoodDTO;
import com.seafood.seafood.entity.Seafood;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SeafoodMapper {

    List<SeafoodDTO> selectSeafoodList(SeafoodDTO seafoodDTO);

    int insert(Seafood seafood);

    int update(Object o, UpdateWrapper updateWrapper);

    int updateById(Seafood seafood);

    int deleteById(Integer id);

    int reduceStock(@Param("seafoodId") Integer seafoodId, @Param("quantity") Double quantity);

    int addStock(Integer seafoodId, Double quantity);
}
