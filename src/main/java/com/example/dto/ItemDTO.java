package com.example.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemDTO {

    private String title; // текст задачи

    private String description; // описание

    private boolean completed; // сделано или нет - status

    private boolean important; // важная или нет
}
