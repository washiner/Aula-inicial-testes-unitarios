package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Calculadora;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculadoraTeste {

    @Test
    void deveSomarDoisNumero(){

        // arrange - prepara - cria o objeto
        Calculadora calc = new Calculadora();

        //act - executa - chama o metodo
       Integer resultado = calc.calcular(10, 30);

        //assert - verifica o resultado
        assertThat(resultado).isEqualTo(40);

    }
}

       // arrange - prepara - cria o objeto

       //act - executa - chama o metodo

       //assert - verifica o resultado
