package com.re.session1.controller;

import com.re.session1.model.dto.response.ApiDataResponse;
import com.re.session1.model.entity.Wish;
import com.re.session1.service.WishService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genie")
@RequiredArgsConstructor
public class WishController {

    private final WishService wishService;


    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Wish>>> getAllWishes() {
        return ResponseEntity.ok(
                ApiDataResponse.<List<Wish>>builder()
                        .success(true)
                        .message("Lấy danh sách lời ước thành công")
                        .data(wishService.findAll())
                        .status(HttpStatus.OK)
                        .build()
        );
    }

     @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Wish>> getWishById(@PathVariable String id) {
        Wish wish = wishService.findById(id);

        return ResponseEntity.ok(
                ApiDataResponse.<Wish>builder()
                        .success(true)
                        .message("Lấy chi tiết lời ước thành công")
                        .data(wish)
                        .status(HttpStatus.OK)
                        .build()
        );
    }


    @PostMapping
    public ResponseEntity<ApiDataResponse<Wish>> createWish(@RequestBody Wish wish) {
        Wish savedWish = wishService.save(wish);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiDataResponse.<Wish>builder()
                                .success(true)
                                .message("Tạo lời ước thành công")
                                .data(savedWish)
                                .status(HttpStatus.CREATED)
                                .build()
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Wish>> updateWish(
            @PathVariable String id,
            @RequestBody Wish request) {

        Wish existingWish = wishService.findById(id);

        existingWish.setName(request.getName());

        Wish updatedWish = wishService.save(existingWish);

        return ResponseEntity.ok(
                ApiDataResponse.<Wish>builder()
                        .success(true)
                        .message("Cập nhật lời ước thành công")
                        .data(updatedWish)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> deleteWish(@PathVariable String id) {
        Wish existingWish = wishService.findById(id);

        wishService.deleteById(existingWish.getId());

        return ResponseEntity.ok(
                ApiDataResponse.<Void>builder()
                        .success(true)
                        .message("Xóa lời ước thành công")
                        .data(null)
                        .status(HttpStatus.OK)
                        .build()
        );
    }
}