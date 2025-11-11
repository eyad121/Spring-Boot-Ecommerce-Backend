package com.ecommerce.controller;

import com.ecommerce.dto.OrderCreateDTO;
import com.ecommerce.dto.OrderDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

        @Autowired
        private OrderService orderService;

        @GetMapping
        public ResponseEntity<List<OrderDTO>> getAllOrders() {
            return ResponseEntity.ok(orderService.getAllOrders());
        }

        @GetMapping("/{id}")
        public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
            return ResponseEntity.ok(orderService.getOrderById(id));
        }

        @GetMapping("/user/{userId}")
        public ResponseEntity<List<OrderDTO>> getOrdersByUserId(@PathVariable Long userId) {
            return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
        }

        @PostMapping
        public ResponseEntity<OrderDTO> createOrder(@Valid @RequestBody OrderCreateDTO orderCreateDTO) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(orderService.createOrder(orderCreateDTO));
        }

        @PatchMapping("/{id}/status")
        public ResponseEntity<OrderDTO> updateOrderStatus(
                @PathVariable Long id,
                @RequestBody Map<String, String> statusUpdate) {
            Order.OrderStatus status = Order.OrderStatus.valueOf(statusUpdate.get("status"));
            return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
            orderService.deleteOrder(id);
            return ResponseEntity.noContent().build();
        }
    }

