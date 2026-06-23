package com.inventory.service;

import com.inventory.dto.OrderSummaryDTO;
import com.inventory.entity.AppUser;
import com.inventory.entity.OrderStatus;
import com.inventory.entity.PurchaseOrder;
import com.inventory.repository.AppUserRepository;
import com.inventory.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired private PurchaseOrderRepository orderRepository;
    @Autowired private AppUserRepository userRepository;

    public OrderSummaryDTO getMySummary() {
        // 1. Định danh User
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUser currentUser = userRepository.findByUsername(username).orElseThrow();

        // 2. Truy xuất thô toàn bộ đơn hàng
        List<PurchaseOrder> allOrders = orderRepository.findAllByUserId(currentUser.getId());

        // 3. LỌC DỮ LIỆU BẰNG STREAM API (Chỉ lấy trạng thái COMPLETED)
        List<PurchaseOrder> completedOrders = allOrders.stream()
                .filter(order -> OrderStatus.COMPLETED.equals(order.getStatus()))
                .toList();

        // 4. TÍNH TỔNG TIỀN (Sử dụng flatMap -> mapToDouble -> sum)
        double totalSpent = completedOrders.stream()
                .flatMap(order -> order.getOrderItems().stream())
                .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                .sum();

        // 5. CHIẾT XUẤT TÊN SẢN PHẨM KHÔNG TRÙNG LẶP (Sử dụng flatMap -> map -> distinct)
        List<String> purchasedItemNames = completedOrders.stream()
                .flatMap(order -> order.getOrderItems().stream())
                .map(item -> item.getProduct().getName())
                .distinct()
                .toList();

        return new OrderSummaryDTO(totalSpent, purchasedItemNames);
    }
}