package com.washiner.projeto_testes;

import com.washiner.projeto_testes.entity.Livro;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LivroTestes {

    @Test
    void  DeveRetornarTituloMaiusculo(){

        Livro livro = new Livro();

        String resultado = livro.formatarTitulo("12345");

        assertThat(resultado).isEqualTo("12345");
    }
}
//ARRANGE — "preparar o cenário"
//java// ARRANGE — preparo tudo que o teste vai precisar antes de executar
/// / aqui eu monto o cenário, crio objetos, defino os dados de entrada
/// / sem isso nao tenho nada pra testar
//Carro carro = new Carro();
//É igual antes de fazer um teste de direção — você precisa do carro na sua frente antes de sair dirigindo. Sem arrange, não tem nada pra testar.
//
//ACT — "executar a ação"
//java// ACT — executo exatamente o que quero testar
//// so uma coisa, so uma linha, so um metodo
//// aqui e onde a acao acontece de verdade
//String resultado = carro.formatarModelo("gol");
//É a ação em si. Você pega o carro e dirige. Só isso. Uma coisa só.
//
//ASSERT — "verificar o resultado"
//java// ASSERT — verifico se o que aconteceu e o que eu esperava
//// se passar, o teste fica verde
//// se falhar, o teste fica vermelho e me mostra o que era esperado e o que veio de verdade
//assertThat(resultado).isEqualTo("GOL");



//Todo teste responde 3 perguntas:
//java@Test
//void nomeDescreveOQueEstaTestando() {
//
//    // ARRANGE — o que eu preciso pra testar?
//    Carro carro = new Carro();
//
//    // ACT — o que eu estou testando?
//    String resultado = carro.formatarModelo("gol");
//
//    // ASSERT — o que eu espero que aconteça?
//    assertThat(resultado).isEqualTo("GOL");
//}
//
//Quando travar, faz essas 3 perguntas em voz alta:
//1. O que eu preciso pra testar?
//→ crio o objeto — Carro carro = new Carro();
//2. O que eu estou testando?
//→ chamo o método — carro.formatarModelo("gol")
//3. O que eu espero que aconteça?
//→ verifico — assertThat(resultado).isEqualTo("GOL")