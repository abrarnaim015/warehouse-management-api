package com.example.warehouse.service;

import com.example.warehouse.dto.ItemRequest;
import com.example.warehouse.dto.ItemResponse;

import java.util.List;

public interface ItemService {

    ItemResponse create(ItemRequest request);

    List<ItemResponse> getAll();

    ItemResponse getById(Long id);

    ItemResponse update(Long id, ItemRequest request);

    void delete(Long id);
}

