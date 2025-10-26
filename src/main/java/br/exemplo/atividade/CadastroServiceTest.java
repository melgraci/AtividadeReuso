package br.exemplo.atividade;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CadastroServiceTest {

    private AuthService auth;
    private CadastroService service;

    @BeforeEach
    void setup() {
        auth = new AuthService();
        service = new CadastroService(auth);
    }

    @Test
    void deveRetornarFalseParaEmailInvalido() {
        boolean resultado = service.cadastrar("invalido@", "123");
        Assertions.assertFalse(resultado);
    }

    @Test
    void deveCadastrarComEmailValidoESenhaValida() {
        boolean resultado = service.cadastrar("aluna@uni.br", "123456");
        Assertions.assertTrue(resultado);

        // Teste de reuso: AuthService funcionando em outro contexto
        String hash = auth.hashSenha("123456");
        Assertions.assertTrue(auth.confereSenha("123456", hash));
        Assertions.assertTrue(auth.isEmailValido("teste@dominio.com"));
    }
}
