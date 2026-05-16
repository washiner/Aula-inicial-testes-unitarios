package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Pet;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PetTestes {

    @Test
    void DeveFormatarNomeEmMaiusculo(){

        //arrange - cria o objeto

        Pet pet = new Pet();

        // act - executa a açao

        String resultado = pet.formatarNome("Shiro");

        // assert - mostra o resultado

        assertThat(resultado).isEqualTo("SHIRO");

    }
}
