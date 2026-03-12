package com.example.warehouse.service.impl;

import com.example.warehouse.dto.ItemRequest;
import com.example.warehouse.dto.ItemResponse;
import com.example.warehouse.entity.Item;
import com.example.warehouse.exception.ItemNotFoundException;
import com.example.warehouse.mapper.ItemMapper;
import com.example.warehouse.repository.ItemRepository;
import com.example.warehouse.service.ItemService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Override
    @Transactional
    public ItemResponse create(ItemRequest request) {
        Item item = itemMapper.toEntity(request);
        Item saved = itemRepository.save(item);
        return itemMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemResponse> getAll() {
        return itemRepository.findAll().stream().map(itemMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ItemResponse getById(Long id) {
        return itemMapper.toResponse(getItemEntity(id));
    }

    @Override
    @Transactional
    public ItemResponse update(Long id, ItemRequest request) {
        Item item = getItemEntity(id);
        itemMapper.updateEntity(request, item);
        return itemMapper.toResponse(itemRepository.save(item));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Item item = getItemEntity(id);
        itemRepository.delete(item);
    }

    private Item getItemEntity(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Item not found: " + id));
    }
}
