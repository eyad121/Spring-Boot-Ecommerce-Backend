package com.ecommerce.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public class OrderCreateDTO {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Order items are required")
    @Size(min = 1, message = "Order must contain at least one item")
    @Valid
    private List<OrderItemCreateDTO> items;

    public OrderCreateDTO() {}

    public OrderCreateDTO(Long userId, List<OrderItemCreateDTO> items) {
        this.userId = userId;
        this.items = items;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<OrderItemCreateDTO> getItems() { return items; }
    public void setItems(List<OrderItemCreateDTO> items) { this.items = items; }
}
