package com.example.demo.models;

import com.example.demo.controllers.ProdutoEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class ProdutoModel {

    @Id
    @GeneratedValue
    Long id;

    private String nome;
    private String descricao;
    private BigDecimal preco;

    @Enumerated
    private ProdutoEnum status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public ProdutoEnum getStatus() {
        return status;
    }

    public void setStatus(ProdutoEnum status) {
        this.status = status;
    }
}
