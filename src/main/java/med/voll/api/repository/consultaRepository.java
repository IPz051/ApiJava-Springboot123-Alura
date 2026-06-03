package med.voll.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import med.voll.api.dominio.consulta.Consulta;

public interface consultaRepository extends JpaRepository<Consulta, Long> {
    
}
