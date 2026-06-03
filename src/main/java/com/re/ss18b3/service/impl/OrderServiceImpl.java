package com.re.ss18b3.service.impl;

import com.re.ss18b3.dto.*;
import com.re.ss18b3.entity.*;
import com.re.ss18b3.repository.*;
import com.re.ss18b3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderItemRepository orderItemRepository;

    private final UserRepository userRepository;

    private final ProductRepository productRepository;

    @Override
    public ApiResponse<Order> createOrder(CreateOrderRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();

        orderRepository.save(order);

        BigDecimal totalMoney = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm id = " + itemRequest.getProductId()));

            BigDecimal priceBuy = product.getPrice();

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceBuy(priceBuy)
                    .build();

            orderItemRepository.save(orderItem);

            BigDecimal itemTotal = priceBuy.multiply(
                    BigDecimal.valueOf(itemRequest.getQuantity())
            );

            totalMoney = totalMoney.add(itemTotal);
            orderItems.add(orderItem);
        }

        order.setTotalMoney(totalMoney);
        order.setOrderItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        return new ApiResponse<>(
                true,
                "Đặt hàng thành công",
                savedOrder,
                HttpStatus.CREATED
        );
    }

    @Override
    public ApiResponse<List<Order>> getMyOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        return new ApiResponse<>(
                true,
                "Lấy lịch sử đơn hàng thành công",
                orderRepository.findByUser(user),
                HttpStatus.OK
        );
    }

    @Override
    public ApiResponse<List<Order>> getAllOrders() {
        return new ApiResponse<>(
                true,
                "Lấy tất cả đơn hàng thành công",
                orderRepository.findAll(),
                HttpStatus.OK
        );
    }

    @Override
    public ApiResponse<Order> updateStatus(Long id, UpdateOrderStatusRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng id = " + id));

        order.setStatus(request.getStatus());

        return new ApiResponse<>(
                true,
                "Cập nhật trạng thái đơn hàng thành công",
                orderRepository.save(order),
                HttpStatus.OK
        );
    }
}
