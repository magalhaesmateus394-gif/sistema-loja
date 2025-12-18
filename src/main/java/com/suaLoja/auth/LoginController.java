package com.sualoja.auth;

import com.sualoja.model.Usuario;
import com.sualoja.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // DTO simples para receber dados do login
    public static class LoginRequest {
        public String email;
        public String senha;
    }

    @PostMapping
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        Usuario usuario = usuarioService.autenticar(request.email, request.senha);

        if (usuario != null) {
            return ResponseEntity.ok("Login bem-sucedido! Usuário: " + usuario.getNome());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email ou senha incorretos");
        }
    }
}
