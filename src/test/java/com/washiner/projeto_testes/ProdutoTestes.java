package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Produto;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ProdutoTestes {

    @Test
    void DeveRetornarNomeMaiusculo(){

        Produto produtoTeste = new Produto();
        String resultado = produtoTeste.formatarNome("CarRinho de corrida");
        assertThat(resultado).isEqualTo("CARRINHO DE CORRIDA");
    }
}
