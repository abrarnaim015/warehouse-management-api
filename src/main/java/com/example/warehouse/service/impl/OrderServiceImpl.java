package com.example.warehouse.service.impl;

import com.example.warehouse.dto.OrderCreateRequest;
import com.example.warehouse.dto.OrderItemCreateRequest;
import com.example.warehouse.dto.OrderResponse;
import com.example.warehouse.entity.Inventory;
import com.example.warehouse.entity.Order;
import com.example.warehouse.entity.OrderItem;
import com.example.warehouse.entity.Variant;
import com.example.warehouse.exception.OutOfStockException;
import com.example.warehouse.exception.VariantNotFoundException;
import com.example.warehouse.mapper.OrderMapper;
import com.example.warehouse.repository.InventoryRepository;
import com.example.warehouse.repository.OrderRepository;
import com.example.warehouse.repository.VariantRepository;
import com.example.warehouse.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final VariantRepository variantRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse create(OrderCreateRequest request) {
        Order order = Order.builder().build();

        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemCreateRequest requestedItem : request.getItems()) {
            int requested = requestedItem.getQuantity();
            if (requested <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order quantity must be greater than zero");
            }

            Variant variant = variantRepository.findById(requestedItem.getVariantId())
                    .orElseThrow(() -> new VariantNotFoundException("Variant not found: " + requestedItem.getVariantId()));

            Inventory inventory = inventoryRepository.findByVariantId(variant.getId())
                    .orElseThrow(() -> new VariantNotFoundException("Inventory not found for variant: " + variant.getId()));

            int available = inventory.getStockQuantity();
            if (available < requested) {
                throw new OutOfStockException("Out of stock for variant " + variant.getId()
                        + ". Available=" + available + ", Requested=" + requested);
            }

            inventory.setStockQuantity(available - requested);
            inventoryRepository.save(inventory);

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .variant(variant)
                    .quantity(requested)
                    .price(variant.getPrice())
                    .build();
            orderItems.add(orderItem);
        }

        order.setItems(orderItems);
        Order saved = orderRepository.save(order);
        return orderMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getAll() {
        return orderRepository.findAll().stream().map(orderMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found: " + id));
        return orderMapper.toResponse(order);
    }
}
