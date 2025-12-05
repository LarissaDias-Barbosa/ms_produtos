package com.dobasicoaoavancado.msprodutos.controller;

import com.dobasicoaoavancado.msprodutos.entity.Produto;
import com.dobasicoaoavancado.msprodutos.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id){
        return produtoRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Produto salvarProduto(@RequestBody  Produto produto){
      return produtoRepository.save(produto);
    }
}
