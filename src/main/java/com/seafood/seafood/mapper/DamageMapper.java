package com.seafood.seafood.mapper;

import com.seafood.seafood.dto.DamageDTO;
import com.seafood.seafood.entity.Damage;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DamageMapper {


    int insert(Damage damage);

    int deleteById(Integer id);

    List<DamageDTO> selectDamageList(DamageDTO damageDTO);
}
