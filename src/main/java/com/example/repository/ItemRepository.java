package com.example.repository;

import com.example.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
    Iterable<Item> findAllByOrderByIdAsc(); // чтобы не сбивался id при update/delete
}
