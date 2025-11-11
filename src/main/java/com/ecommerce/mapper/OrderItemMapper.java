package com.ecommerce.mapper;

import com.ecommerce.dto.OrderItemDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapper {
    public OrderItemDTO toDTO(OrderItem item) {
        if (item == null) return null;

        Double subtotal = item.getPrice() * item.getQuantity();

        return new OrderItemDTO(
                item.getId(),
                item.getOrder().getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                item.getPrice(),
                subtotal
        );
    }

    // If you need to create OrderItem from DTO
    public OrderItem toEntity(OrderItemDTO dto, Order order, Product product) {
        if (dto == null) return null;

        OrderItem item = new OrderItem();
        item.setId(dto.getId());
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(dto.getQuantity());
        item.setPrice(dto.getPrice());

        return item;
    }
}
