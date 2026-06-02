package med.voll.api.controller;

import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import jakarta.validation.Valid;
import med.voll.api.dominio.Usuario;
import med.voll.api.dto.LoginDto;
import med.voll.api.dto.TokenDto;
import med.voll.api.security.TokenService;

@RestController
@RequestMapping("/auth")
public class AutenticacaoController {

    private final AuthenticationManager manager;
    private final PasswordEncoder encoder;
    private final TokenService tokenService;

    public AutenticacaoController(
            AuthenticationManager manager,
            PasswordEncoder encoder,
            TokenService tokenService) {
        this.manager = manager;
        this.encoder = encoder;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDto> login(@RequestBody @Valid LoginDto login) {

        var token = new UsernamePasswordAuthenticationToken(
                login.login(),
                login.senha());

        var authentication = manager.authenticate(token);
        var tokenJwt = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new TokenDto(tokenJwt));

    }

    @GetMapping("/teste-jwt")
    public String testeJwt() {

        return JWT.create()
                .withSubject("teste")
                .sign(Algorithm.HMAC256("123"));
    }

}
