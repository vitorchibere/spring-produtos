package com.spring.atividade.controllers;

import com.spring.atividade.models.ProdutoModel;
import com.spring.atividade.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/pessoas")
public class PessoaController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<ProdutoModel> findAll(){
        return produtoService.findAll();

    }

    @PostMapping
    public ProdutoModel criarProdutoModel(ProdutoModel produtoModel) {
        return produtoService.criarProduto(produtoModel);
    }


}