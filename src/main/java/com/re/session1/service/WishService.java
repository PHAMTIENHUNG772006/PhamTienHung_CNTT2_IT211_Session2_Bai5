package com.re.session1.service;

import com.re.session1.model.entity.Wish;

import java.util.List;

public interface WishService {
    List<Wish> findAll();
    Wish save(Wish wish);
    Wish findById(String id);
    Boolean deleteById(String id);
    Boolean existsById(String id);
}
