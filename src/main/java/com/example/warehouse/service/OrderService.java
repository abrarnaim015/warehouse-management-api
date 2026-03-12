package com.example.warehouse.service;

import com.example.warehouse.dto.OrderCreateRequest;
import com.example.warehouse.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse create(OrderCreateRequest request);

    List<OrderResponse> getAll();

    OrderResponse getById(Long id);
}

