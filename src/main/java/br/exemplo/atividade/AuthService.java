package br.exemplo.atividade;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class AuthService {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // (a) Validação de e-mail usando commons-validator
    public boolean isEmailValido(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EmailValidator.getInstance().isValid(email);
    }

    // (b) Geração de hash seguro com BCrypt
    public String hashSenha(String senha) {
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
        }
        return encoder.encode(senha);
    }

    // (c) Conferência de senha
    public boolean confereSenha(String senha, String hash) {
        if (senha == null || hash == null) {
            return false;
        }
        return encoder.matches(senha, hash);
    }
}
