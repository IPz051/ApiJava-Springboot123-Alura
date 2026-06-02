package med.voll.api.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import med.voll.api.security.TokenService;

// Filtro de segurança que vai ser executado a cada requisição que chegar no servidor.
@WebFilter(urlPatterns = "/api/**")
@Component("legacySecurityFilter")
public class FilterSecurity extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        var path = request.getServletPath();
        return path == null || !path.startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws IOException, ServletException {

        try {
            var tokenJwt = recuperarToken(request);
            if (tokenJwt == null) {
                throw new RuntimeException("Token não informado");
            }
            var subject = tokenService.getSubject(tokenJwt);
            request.setAttribute("subject", subject);
        } catch (RuntimeException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // Chama o próximo filtro na cadeia de filtros.
        // Se não houver mais filtros, a requisição será processada.
        // Se quiser interromper e não chamar a proxima requisição , não usar o
        // doFilter.
        filterChain.doFilter(request, response);
    }

    public String recuperarToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null) {
            return null;
        }
        if (!authorizationHeader.startsWith("Bearer ")) {
            return null;
        }
        return authorizationHeader.replace("Bearer ", "");
    }

}
