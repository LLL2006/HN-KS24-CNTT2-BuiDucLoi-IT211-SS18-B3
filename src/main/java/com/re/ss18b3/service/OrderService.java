package com.re.ss18b3.service;


import com.re.ss18b3.dto.ApiResponse;
import com.re.ss18b3.dto.CreateOrderRequest;
import com.re.ss18b3.dto.UpdateOrderStatusRequest;
import com.re.ss18b3.entity.Order;

import java.util.List;

public interface OrderService {

    ApiResponse<Order> createOrder(CreateOrderRequest request, String email);

    ApiResponse<List<Order>> getMyOrders(String email);

    ApiResponse<List<Order>> getAllOrders();

    ApiResponse<Order> updateStatus(Long id, UpdateOrderStatusRequest request);
}
