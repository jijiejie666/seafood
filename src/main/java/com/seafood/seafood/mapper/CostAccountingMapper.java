package com.seafood.seafood.mapper;

import com.seafood.seafood.dto.CostQueryDTO;
import com.seafood.seafood.entity.CostAccounting;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CostAccountingMapper {
    List<CostAccounting> selectCostList(CostQueryDTO query);

    int insert(CostAccounting cost);

    int updateById(CostAccounting cost);

    int deleteById(Integer id);
}
