package med.voll.api.controller;

import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import med.voll.api.dto.LoginDto;

@RestController
@RequestMapping("/auth")
public class AutenticacaoController {

    private final AuthenticationManager manager;
    private final PasswordEncoder encoder;

    public AutenticacaoController(
            AuthenticationManager manager,
            PasswordEncoder encoder
    ) {
        this.manager = manager;
        this.encoder = encoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginDto login) {

        var token = new UsernamePasswordAuthenticationToken(
                login.login(),
                login.senha()
        );

        var authentication = manager.authenticate(token);

        return ResponseEntity.ok(authentication);
    }
}