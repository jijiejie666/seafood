package com.seafood.seafood.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.seafood.seafood.dto.DamageDTO;
import com.seafood.seafood.entity.Damage;
import com.seafood.seafood.entity.DamageRecord;
import com.seafood.seafood.entity.Seafood;
import com.seafood.seafood.mapper.DamageMapper;
import com.seafood.seafood.mapper.SeafoodMapper;
import com.seafood.seafood.service.DamageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DamageServiceImpl implements DamageService {
    @Autowired
    private DamageMapper damageMapper;

    @Autowired
    private SeafoodMapper seafoodMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveDamage(Damage damage) {
        // 1. 设置报损时间
        damage.setReportTime(LocalDateTime.now());

        // 2. 插入报损记录
        int rows = damageMapper.insert(damage);

        if (rows > 0) {
            // 3. 调用自定义的 MyBatis 方法扣减库存
            int updateRows = seafoodMapper.reduceStock(damage.getSeafoodId(), damage.getQuantity());

            // 如果 updateRows 为 0，说明库存不足（因为 SQL 里有 stock_lower >= quantity 限制）
            if (updateRows == 0) {
                throw new RuntimeException("库存不足，报损失败");
            }
            return true; // ！！！这里必须返回 true，否则 Controller 会报操作失败
        }
        return false;
    }

    @Override
    public boolean removeById(Integer id) {
        return damageMapper.deleteById(id) > 0;
    }

    @Override
    public List<DamageDTO> findDamageList(DamageDTO damageDTO) {
        // 调用 Mapper 执行带 LEFT JOIN 的 SQL 查询
        List<DamageDTO> list = damageMapper.selectDamageList(damageDTO);

        // 如果查询结果为 null，返回一个空数组，防止前端报错
        return list != null ? list : new ArrayList<>();
    }
}
