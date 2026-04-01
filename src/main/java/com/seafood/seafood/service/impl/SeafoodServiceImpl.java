package com.seafood.seafood.service.impl;

import com.seafood.seafood.dto.SeafoodDTO;
import com.seafood.seafood.entity.Seafood;
import com.seafood.seafood.mapper.SeafoodMapper;
import com.seafood.seafood.service.SeafoodService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeafoodServiceImpl implements SeafoodService {
    @Autowired
    private SeafoodMapper seafoodMapper;
    @Override
    public List<SeafoodDTO> findSeafoodList(SeafoodDTO seafoodDTO) {
        return seafoodMapper.selectSeafoodList(seafoodDTO);
    }

    /**
     * 新增库存
     * @param seafoodDTO
     * @return
     */
    @Override
    public boolean save(SeafoodDTO seafoodDTO) {
        Seafood seafood = new Seafood();
        // 将 DTO 中的属性拷贝到实体类 Seafood 中
        BeanUtils.copyProperties(seafoodDTO, seafood);

        // 调用 MyBatis Plus BaseMapper 的插入方法
        // insert 返回受影响的行数，大于 0 表示成功
        int rows = seafoodMapper.insert(seafood);
        return rows > 0;
    }

    @Override
    public boolean updateById(SeafoodDTO seafoodDTO) {
        Seafood seafood = new Seafood();
        // 关键：将 DTO 的值拷贝给实体类，MyBatis Plus 会根据实体类的 ID 进行更新
        BeanUtils.copyProperties(seafoodDTO, seafood);

        // 使用 MyBatis Plus 提供的 updateById 方法
        int rows = seafoodMapper.updateById(seafood);
        return rows > 0;
    }

    @Override
    public boolean removeById(Integer id) {
        int rows = seafoodMapper.deleteById(id);
        return rows > 0;
    }
}
