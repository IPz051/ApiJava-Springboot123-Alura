package med.voll.api.security;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;

import med.voll.api.dominio.Usuario;

@Service
public class TokenService {

    private final String secret = "minha-chave-secreta";

    public String gerarToken(Usuario usuario) {

        return JWT.create()
                .withIssuer("vollmed-api")
                .withSubject(usuario.getLogin())
                .withExpiresAt(dataExpiracao())
                .withExpiresAt(dataExpiracao())
                .sign(Algorithm.HMAC256(secret));
    }


    private Instant dataExpiracao() {
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-03:00"));
    }

    public String validarToken(String token){
        return JWT.require(Algorithm.HMAC256(secret))
                .withIssuer("vollmed-api")
                .build()
                .verify(token)
                .getSubject();
    }

    public String getSubject(String tokenJWT){
        try {
            var algoritimo = Algorithm.HMAC256(secret);
            return JWT.require(algoritimo)
                    .withIssuer("vollmed-api")
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
        } catch (JWTVerificationException e) {
            throw new RuntimeException("Token inválido ou expirado");
        }
    }
}