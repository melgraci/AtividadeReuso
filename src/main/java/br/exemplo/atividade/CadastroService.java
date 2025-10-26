package br.exemplo.atividade;

public class CadastroService {
    private final AuthService auth;

    // Injeção via construtor
    public CadastroService(AuthService auth) {
        this.auth = auth;
    }

    public boolean cadastrar(String email, String senha) {
        if (!auth.isEmailValido(email)) {
            System.out.println("E-mail inválido");
            return false;
        }

        try {
            String hash = auth.hashSenha(senha);
            System.out.println("Usuário salvo com hash: " + hash);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
            return false;
        }
    }
}
