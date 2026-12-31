package com.gabriel.api;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final List<Produto> produtos = List.of(new Produto(1L,"Teclado",199.90), new Produto(2L,"Mouse",99.90));
    @GetMapping public List<Produto> listar() { return produtos; }
    @GetMapping("/{id}") public Produto buscar(@PathVariable Long id) { return produtos.stream().filter(p -> p.id().equals(id)).findFirst().orElseThrow(); }
    record Produto(Long id, String nome, double preco) {}
}
