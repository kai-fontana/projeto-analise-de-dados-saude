package com.fullstack.skillo.projeto_analise_nutricao.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration //Anotação que diz ao Spring que essa classe é uma fonte de BEANS
public class AppConfiguration {

    @Bean //Informa que esse metodo deve criar e retornar um obj que o conteiner IOC vai cuidar
    public RestTemplate restTemplate() {
        return new RestTemplate();
    } //Cria e retorna o resttemplate
}
