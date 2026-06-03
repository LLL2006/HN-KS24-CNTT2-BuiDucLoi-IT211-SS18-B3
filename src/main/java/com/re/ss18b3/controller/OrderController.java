package com.re.ss18b3.controller;


import com.re.ss18b3.dto.*;
import com.re.ss18b3.entity.Order;
import com.re.ss18b3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ResponseEntity<ApiResponse<Order>> createOrder(
            @RequestBody CreateOrderRequest request,
            Authentication authentication
    ) {
        ApiResponse<Order> response =
                orderService.createOrder(request, authentication.getName());

        return new ResponseEntity<>(
                response,
                response.getHttpStatus()
        );
    }

    @GetMapping("/my")
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public ResponseEntity<ApiResponse<List<Order>>> getMyOrders(
            Authentication authentication
    ) {
        ApiResponse<List<Order>> response =
                orderService.getMyOrders(authentication.getName());

        return new ResponseEntity<>(
                response,
                response.getHttpStatus()
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_STAFF', 'ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<List<Order>>> getAllOrders() {
        ApiResponse<List<Order>> response =
                orderService.getAllOrders();

        return new ResponseEntity<>(
                response,
                response.getHttpStatus()
        );
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAuthority('ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Order>> updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateOrderStatusRequest request
    ) {
        ApiResponse<Order> response =
                orderService.updateStatus(id, request);

        return new ResponseEntity<>(
                response,
                response.getHttpStatus()
        );
    }
}
