package com.example.base_project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        if (id > 10) { // Simulando que só existem IDs até 10
            throw new RecursoNaoEncontradoException("Produto com ID " + id + " não encontrado.");
        }
        return new Produto(id, "Teclado Mecânico", 350.00);
    }

}
