
package br.com.baozistore.controller;

import br.com.baozistore.model.Produto;
import br.com.baozistore.service.ProdutoService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Listar todos os produtos
    @GetMapping
    public List<Produto> listarTodos() {
        return produtoService.listarTodos();
    }

    // Buscar produto por ID
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }

    // Cadastrar produto
    @PostMapping
    public ResponseEntity<Produto> salvar(
            @Valid @RequestBody Produto produto) {

        Produto salvo = produtoService.salvar(produto);

        return ResponseEntity.status(201).body(salvo);
    }

    // Atualizar produto
    @PutMapping("/{id}")
    public Produto atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Produto produto) {

        return produtoService.atualizar(id, produto);
    }

    // Excluir produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        produtoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
