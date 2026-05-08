package com.spring.atividade.repositories;

import com.spring.atividade.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public class ProdutoRepository extends JpaRepository <ProdutoModel, Long> {

}
