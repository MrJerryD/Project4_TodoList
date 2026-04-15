package com.example.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table
@Getter
@Setter
public class Item {
    // id, title, desc, image, price
    // id, title, completed, important, description

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // текст задачи

    private String description; // описание

    private boolean completed; // сделано или нет - status

    private boolean important; // важная или нет
}
