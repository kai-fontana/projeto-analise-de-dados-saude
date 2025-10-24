package com.fullstack.skillo.projeto_analise_nutricao.model;

import lombok.Data;

@Data //Anotacao do lombok pros getters, setters e etc
public class Produto {
    private String nome;
    private String marca;
    private String ingredientes;
    private String link;

    public Produto(String nome, String marca, String ingredientes, String link) {
        this.nome = nome;
        this.marca = marca;
        this.ingredientes = ingredientes;
        this.link = link;
    }

    //Metodo pra formatar a saida de dados
    public String exibirDetalhes() {
        return String.format(
                "Produto: %s\nMarca: %s\nIngredientes: %s\nOutros detalhes: %s", this.nome,
                 this.marca,
                 this.ingredientes,
                 this.link
        );
    }
}
