package com.fullstack.skillo.projeto_analise_nutricao.controller;

import com.fullstack.skillo.projeto_analise_nutricao.model.Produto;
import com.fullstack.skillo.projeto_analise_nutricao.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller //Diz que a classe é um controller MVC
public class ProdutoController {

    private final ProdutoService produtoService; //armazena instancia do Service(DI)

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/") //Indica que a porta de saida é a padrao 8080
    //assim capturo o parametro da URl "?q=" e e com o "required=false" digo que a pagina roda mesmo sem o parametro
    public String index(@RequestParam(name = "q", required = false) String termoPesquisa, Model model) {
        //add o termo de pesquisa ao Model
        model.addAttribute("termoPesquisa", termoPesquisa);

        //Verifica se a busca está vazia
        if (termoPesquisa != null && !termoPesquisa.trim().isEmpty()) {
            //Chama o service e obtem e formata a lista de objs de negocio
            List<Produto> resultados = produtoService.buscarFormatar(termoPesquisa);

            //usa o metodo exibirDetalhes() de cada obj produto para criar uma lista de Strings pra exibir
            List<String> textosFormatados = resultados.stream()
                    .map(Produto::exibirDetalhes)
                    .collect(Collectors.toList());
            model.addAttribute("textosFormatados", textosFormatados);
        }
        return "index"; //Diz pro spring rodar no template de thymeleaf chamado index.html
    }
}
