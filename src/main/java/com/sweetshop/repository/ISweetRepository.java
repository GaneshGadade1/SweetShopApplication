package com.sweetshop.repository;

import java.util.List;

import com.sweetshop.model.Sweet;

public interface ISweetRepository {
    Sweet save(Sweet sweet);
    List<Sweet> findAll();
    Sweet findById(Long id);
    void deleteById(Long id);
}
