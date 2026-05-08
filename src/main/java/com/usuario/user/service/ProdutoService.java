package com.usuario.user.service;


import com.usuario.user.model.ProdutoModel;
import com.usuario.user.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<ProdutoModel> findAll() {
        return produtoRepository.findAll();
    }

    public Optional<ProdutoModel> findById(Long id) {
        return produtoRepository.findById(id);
    }

    public ProdutoModel cadastro(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public void delete(Long id) {
        produtoRepository.deleteById(id);
    }

    public ProdutoModel update( Long id,ProdutoModel produtoModel) {
        ProdutoModel produto = produtoRepository.findById(id).get();
        produto.setNomeProduto(produtoModel.getNomeProduto());
        produto.setPrecoProduto(produtoModel.getPrecoProduto());
        return produtoRepository.save(produto);



    }
}
