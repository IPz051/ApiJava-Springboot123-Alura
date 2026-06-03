package med.voll.api.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import med.voll.api.dominio.consulta.Consulta;


public record AgendamentoDto(
    Long id,
    Long idMedico,
    Long idPaciente,
    
    @NotNull
    LocalDateTime dataHoraAgendamento
) {
    public AgendamentoDto(Consulta consulta) {
        this(consulta.getId(), 
             consulta.getMedico().getId(), 
             consulta.getPaciente().getId(), 
             consulta.getData());
    }
}
