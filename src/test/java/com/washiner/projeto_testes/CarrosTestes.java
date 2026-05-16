package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Carro;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


public class CarrosTestes {

    @Test
    void deveFormatarNome() {


        //arrange - cria cenario - cria o objeto

        Carro carro = new Carro();

        // act - faz a açao chama o metodo

        String resultado = carro.formatarNome("maverick");

        // assert - mostra o resultado

        assertThat(resultado).isEqualTo("MAVERICK");
    }
}
