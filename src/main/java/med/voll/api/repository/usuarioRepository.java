package med.voll.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import med.voll.api.dominio.Usuario;

public interface usuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByLogin(String login);
}
