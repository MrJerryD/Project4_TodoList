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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



}
