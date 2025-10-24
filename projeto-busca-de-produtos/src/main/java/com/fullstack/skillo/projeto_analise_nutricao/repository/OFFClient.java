package com.fullstack.skillo.projeto_analise_nutricao.repository;

import com.fullstack.skillo.projeto_analise_nutricao.model.OFFResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component //Marca essa classe como um BEAN generico do Spring
public class OFFClient {

    private final RestTemplate restTemplate; //Armazena o restTemplate

    private static final String API_URL = "https://world.openfoodfacts.org/cgi/search.pl";

    //DI por construtor, Spring ve que restTemplate é necessario
    public OFFClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    //Metodo principal que faz a busca acontecer
    public OFFResponse buscarProdutos(String termoPesquisa) {

        //Formata a url de busca, inclui termos de pesquisa, obtem JSON e limita a pagina
        String url = String.format("%s?search_terms=%s&query_type=product&search_simple=1&action=process&json=1&page_size=5",
                API_URL, termoPesquisa);

        //Tratamento de exceção
        try {
            //Chaama a API, requisição HTTP GET na URL e converte a resposta JSON para um obj JAVA do tipo OFFRsponse
            return restTemplate.getForObject(url, OFFResponse.class);
        } catch (Exception e) {
            //Caso isso não seja possível, retorna um obj vazio
            System.err.println("Erro no consumo da API: " +e.getMessage());
            return new OFFResponse();
        }
    }
}
