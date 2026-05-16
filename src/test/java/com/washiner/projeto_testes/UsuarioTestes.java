package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Usuario;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UsuarioTestes {

    @Test
    void DeveFormatarEmail(){

        //arrange - prepara e cria objeto

        Usuario usuarioEmail = new Usuario();

        //act - executa - chama o metodo

        String resultado = usuarioEmail.formatarEmail("WASHINER@GMAIL.COM");

        //assert - mostra o resultado esperado

        assertThat(resultado).isEqualTo("washiner@gmail.com");
    }
}
