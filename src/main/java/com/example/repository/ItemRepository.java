package com.example.repository;

import com.example.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
//    Iterable<Item> findAllByOrderByIdAsc(); // чтобы не сбивался id при update/delete

    List<Item> findAllByOrderByIdAsc(); // чтобы при зминении не прыгало никуда
}
