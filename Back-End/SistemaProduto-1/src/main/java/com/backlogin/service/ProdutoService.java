package com.backlogin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.backlogin.entity.Produto;
import com.backlogin.repository.ProdutoRepository;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    /*public List<Produto> getAllProdutos() {
        return produtoRepository.findAll();
    } */
    
    public List<Produto> getAllProdutos() {
        return produtoRepository.findAllByOrderByNomeAsc();
    }

    public Produto getProdutoById(Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.orElse(null);
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto updateProduto(Long id, Produto updatedProduto) {
        Optional<Produto> existingProduto = produtoRepository.findById(id);
        if (existingProduto.isPresent()) {
            updatedProduto.setId(id);
            return produtoRepository.save(updatedProduto);
        }
        return null;
    }

    public Boolean deleteProduto(Long id) {
        Optional<Produto> existingProduto = produtoRepository.findById(id);
        if (existingProduto.isPresent()) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
