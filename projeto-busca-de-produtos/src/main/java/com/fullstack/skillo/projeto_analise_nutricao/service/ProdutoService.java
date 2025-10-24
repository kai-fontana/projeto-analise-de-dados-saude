package com.fullstack.skillo.projeto_analise_nutricao.service;

import com.fullstack.skillo.projeto_analise_nutricao.model.OFFResponse;
import com.fullstack.skillo.projeto_analise_nutricao.model.Produto;
import com.fullstack.skillo.projeto_analise_nutricao.repository.OFFClient;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service //Lógica de negocio (injetada no ProdutoController)
public class ProdutoService {

    private final OFFClient client; //Armazena a instancia do OFFClient(DI)

    public ProdutoService(OFFClient client) {
        this.client = client;
    } //construtor para essa DI

    //Metodo principal que define a busca e formatação de dados
    public List<Produto> buscarFormatar(String termo) {

        if (termo == null || termo.trim().isEmpty()) {
            return Collections.emptyList();
        }

        //CHama o metodo na camada de cliente  para buscar os dados da API
        OFFResponse response = client.buscarProdutos(termo);

        if (response == null || response.produtos == null) {
            return Collections.emptyList();
        }
        //iniciaa o processamentop da lista de produtos recebida (Stream API)
        return response.produtos.stream()
                .map(apiProduto -> {
                    String nome =(apiProduto.nomePt != null && !apiProduto.nomePt.isEmpty()) ?
                            apiProduto.nomePt : apiProduto.nomeGeral; //Tenta usar o nome em portugues, se n der usa o que tiver

                    //Se nao houver nenhum ou estiver nulo
                    if (nome == null || nome.trim().isEmpty()) {
                        nome = "Nome não encontrado";
                    }

                    //Tenta usar o nome em portugues, se n der usa o que tiver
                    String ingredientes = (apiProduto.ingredientesPt != null && !apiProduto.ingredientesPt.isEmpty()) ? apiProduto.ingredientesPt : apiProduto.ingredientesGeral;

                    //Se nao houver nenhum ou estiver nulo
                    if (ingredientes == null || ingredientes.trim().isEmpty()) {
                        ingredientes = "Não foi possível encontrar a lista de ingredientes.";
                    }

                    //Cria a instancia do obj já com os dados ajeitadinhos
                    Produto produto = new Produto(
                          nome,
                          apiProduto.marca,
                          ingredientes,
                          apiProduto.link
                    );

                    return produto;
                })
                .collect(Collectors.toList()); //Finaliza o stream transformando em uma lista de objs de Produto
    }

}
