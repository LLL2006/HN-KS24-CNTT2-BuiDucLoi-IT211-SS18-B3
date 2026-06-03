package com.re.ss18b3.controller;

import com.re.ss18b3.dto.ApiResponse;
import com.re.ss18b3.entity.Product;
import com.re.ss18b3.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts() {
        return new ResponseEntity<>(
                new ApiResponse<>(
                        true,
                        "Lấy danh sách sản phẩm thành công",
                        productService.getAllProducts(),
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Product>> createProduct(
            @RequestBody Product product
    ) {
        return new ResponseEntity<>(
                new ApiResponse<>(
                        true,
                        "Thêm sản phẩm thành công",
                        productService.createProduct(product),
                        HttpStatus.CREATED
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product
    ) {
        return new ResponseEntity<>(
                new ApiResponse<>(
                        true,
                        "Cập nhật sản phẩm thành công",
                        productService.updateProduct(id, product),
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Object>> deleteProduct(
            @PathVariable Long id
    ) {
        productService.deleteProduct(id);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        true,
                        "Xóa sản phẩm thành công",
                        null,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }
}
