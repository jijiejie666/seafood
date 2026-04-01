package com.seafood.seafood.service;

import com.seafood.seafood.dto.DamageDTO;
import com.seafood.seafood.entity.Damage;
import com.seafood.seafood.entity.DamageRecord;

import java.util.List;

public interface DamageService {




    boolean saveDamage(Damage damage);

    boolean removeById(Integer id);

    List<DamageDTO> findDamageList(DamageDTO damageDTO);
}
