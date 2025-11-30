package com.ecommerce.mapper;

import com.ecommerce.dto.OrderItemCreateDTO;
import com.ecommerce.dto.OrderItemDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.*;
import java.util.List;


@Mapper(componentModel = "spring")
public interface  OrderItemMapper {
    // ========== ENTITY → DTO ==========
    @Mapping(source = "order.id", target = "orderId")
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    @Mapping(target = "subtotal", expression = "java(item.getPrice() * item.getQuantity())")
    OrderItemDTO toDTO(OrderItem item);

    List<OrderItemDTO> toDTOList(List<OrderItem> items);


    // POST
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)   // manually set in service
    @Mapping(target = "product", ignore = true) // manually set in service
    @Mapping(target = "price", ignore = true)   // set from product.getPrice()
    OrderItem toEntity(OrderItemCreateDTO dto);


    // ========== AFTER MAPPING (set product + order) ==========
    @AfterMapping
    default void linkOrderAndProduct(
            OrderItemCreateDTO dto,
            @MappingTarget OrderItem item,
            @Context Order order,
            @Context Product product
    ) {
        item.setOrder(order);
        item.setProduct(product);
        item.setPrice(product.getPrice()); // ensure price never null
    }
}
