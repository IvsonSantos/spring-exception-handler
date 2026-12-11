package com.example.base_project.controller;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Produto {

    private Long id;
    private String nome;
    private Double preco;

}
