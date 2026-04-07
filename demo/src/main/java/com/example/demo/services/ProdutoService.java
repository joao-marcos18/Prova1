package com.example.demo.services;

import com.example.demo.models.ProdutoModel;
import com.example.demo.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    ProdutoRepository produtoRepository;

    public List<ProdutoModel> findAll(){
       return produtoRepository.findAll();
    }

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public ProdutoModel buscarPorId(Long id){
        return produtoRepository.getById(id);
    }

    public ProdutoModel atualizarProduto(Long id, ProdutoModel produtoModel){
        ProdutoModel newprodutomodel = produtoRepository.findById(id).get();
        return produtoRepository.save(produtoModel);
    }

    public void deletarProduto(Long id){
        ProdutoModel newprodutomodel = produtoRepository.findById(id).get();
        produtoRepository.deleteById(id);
    }
}
