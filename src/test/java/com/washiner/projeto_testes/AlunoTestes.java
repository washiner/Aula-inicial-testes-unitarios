package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Aluno;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AlunoTestes {

    @Test
    void DeveFormatarExercicio(){

        //arrange - cria objeto e monta o cenario

        Aluno aluno = new Aluno();

        //act - o duble executa a acao

        String resultado = aluno.exercicio("Bugaru");

        // assert - resultado esperado

        assertThat(resultado).isEqualTo("BUGARU");

    }
}
