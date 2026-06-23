
package com.inventory.controller;
import com.inventory.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory/orders")
public class OrderController {
    @Autowired private OrderService orderService;

    @GetMapping("/my-summary")
    public ResponseEntity<?> getMySummary() {
        return ResponseEntity.ok(orderService.getMySummary());
    }
}