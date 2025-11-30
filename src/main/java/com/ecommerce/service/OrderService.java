package com.ecommerce.service;

import com.ecommerce.dto.OrderCreateDTO;
import com.ecommerce.dto.OrderDTO;
import com.ecommerce.dto.OrderItemCreateDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.mapper.OrderItemMapper;
import com.ecommerce.mapper.OrderMapper;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        ProductRepository productRepository,
                        OrderMapper orderMapper,
                        OrderItemMapper orderItemMapper) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
    }

    // GET ALL ORDERS
    public List<OrderDTO> getAllOrders() {
        return orderMapper.toDTOList(orderRepository.findAll());
    }

    // GET ORDER BY ID
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return orderMapper.toDTO(order);
    }

    // GET ORDERS BY USER
    public List<OrderDTO> getOrdersByUserId(Long userId) {
        return orderMapper.toDTOList(orderRepository.findByUserId(userId));
    }

    // CREATE ORDER
    public OrderDTO createOrder(OrderCreateDTO orderCreateDTO) {
        // 1 Fetch user
        User user = userRepository.findById(orderCreateDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        // 2 Prepare list of OrderItem
        List<OrderItem> items = new ArrayList<>();
        double total = 0.0;
        for (OrderItemCreateDTO itemDTO : orderCreateDTO.getItems()) {
            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            if (product.getStock() < itemDTO.getQuantity()) {
                throw new InsufficientStockException("Not enough stock");
            }
            // Create OrderItem
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());
            item.setPrice(product.getPrice());
            items.add(item);
            // update total
            total += product.getPrice() * itemDTO.getQuantity();
            // update product stock
            product.setStock(product.getStock() - itemDTO.getQuantity());
        }
        // 3 Create Order
        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(total);
        order.setStatus(Order.OrderStatus.PENDING);
        // link items → order
        items.forEach(i -> i.setOrder(order));
        order.setOrderItems(items);
        // 4 Save order
        Order savedOrder = orderRepository.save(order);
        // 5 Return DTO
        return orderMapper.toDTO(savedOrder);
    }

    // UPDATE ORDER STATUS
    public OrderDTO updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        order.setStatus(status);
        Order updated = orderRepository.save(order);
        return orderMapper.toDTO(updated);
    }

    // DELETE ORDER
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}

