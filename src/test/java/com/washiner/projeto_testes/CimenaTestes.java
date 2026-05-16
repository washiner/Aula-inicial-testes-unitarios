package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Cinema;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CimenaTestes {

    @Test
    void DeveFormatarNomeDoFilme(){

        //arrange cria o objeto
        Cinema filme = new Cinema();

        // act executa açao

       String resultado = filme.formatarFilme("A terra prometida");

        // assert

        assertThat(resultado).isEqualTo("A TERRA PROMETIDA");


    }
}
