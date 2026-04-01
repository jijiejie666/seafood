package com.seafood.seafood.service;

import com.seafood.seafood.dto.SeafoodDTO;

import java.util.List;

public interface SeafoodService {
    List<SeafoodDTO> findSeafoodList(SeafoodDTO seafoodDTO);

    boolean save(SeafoodDTO seafoodDTO);

    boolean updateById(SeafoodDTO seafoodDTO);

    boolean removeById(Integer id);
}
