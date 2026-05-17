package com.re.session1.service;

import com.re.session1.exception.ResourceNotFoundException;
import com.re.session1.model.entity.Wish;
import com.re.session1.repository.WishRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishServiceImpl implements WishService {

    private final WishRepository wishRepository;
    private static int wishesRemaining = 3;

    @Override
    public List<Wish> findAll() {
        return wishRepository.findAll();
    }

    @Override
    public Wish save(Wish wish) {
        return wishRepository.save(wish);
    }

    @Override
    public Wish findById(String id) {
        return wishRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy lời ước với id: " + id
                        )
                );
    }

    @Override
    public Boolean deleteById(String id) {

        Wish wish = findById(id);

        wishRepository.delete(wish);
        return true;
    }

    @Override
    public Boolean existsById(String id) {
        return wishRepository.existsById(id);
    }
}