package com.fullstack.skillo.projeto_analise_nutricao.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

//Serve para mapear e desserializar o JSON da API para os objetos Java (DTOs)
@JsonIgnoreProperties(ignoreUnknown = true) //Anotacao do jackson, ignora qualquer campo sem ser esses
public class OFFResponse {
    //Varios campos estao sendo mapeados:
    @JsonProperty("products")
    public List<ProdutoApi> produtos;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProdutoApi {
        @JsonProperty("product_name_pt")
        public String nomePt;

        @JsonProperty("product_name")
        public String nomeGeral;

        @JsonProperty("brands")
        public String marca;

        @JsonProperty("ingredients_text_pt")
        public String ingredientesPt;

        @JsonProperty("ingredients_text")
        public String ingredientesGeral;

        @JsonProperty("url")
        public String link;
    }
}
