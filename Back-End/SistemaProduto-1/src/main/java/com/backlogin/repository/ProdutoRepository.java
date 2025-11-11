package com.backlogin.repository;

import com.backlogin.entity.Produto;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
    List<Produto> findAllByOrderByNomeAsc();

}
