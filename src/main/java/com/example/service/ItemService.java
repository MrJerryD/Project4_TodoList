package com.example.service;

import com.example.dto.ItemDTO;
import com.example.models.Item;
import com.example.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    @Autowired
    private ItemRepository itemRepository;

    // ADD (CREATE)
//    public void add(String title, String description, boolean important) {
//        Item item = new Item();
//        item.setTitle(title);
//        item.setDescription(description);
//        item.setImportant(important);
//        itemRepository.save(item);
//    }
    public void add(ItemDTO itemDTO) {
        Item item = new Item();
        item.setTitle(itemDTO.getTitle());
        item.setDescription(itemDTO.getDescription());
        item.setImportant(itemDTO.isImportant());
        itemRepository.save(item);
    }

    // UPDATE
//    public void update(Long id, String title, String description, boolean completed, boolean important) {
//        Item item = itemRepository.findById(id).orElseThrow(); // ✅ берём старый
//        item.setTitle(title);
//        item.setDescription(description);
//        item.setImportant(important);
//        item.setCompleted(completed); // 👈 вот это
//        itemRepository.save(item);
//    }
    public void update(Long id, ItemDTO dto) {
        Item item = itemRepository.findById(id).orElseThrow();

        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setImportant(dto.isImportant());
        item.setCompleted(dto.isCompleted());

        itemRepository.save(item);
    }
}
