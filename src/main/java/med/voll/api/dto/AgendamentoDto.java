package med.voll.api.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;


public record AgendamentoDto(
    Long id,
    Long idMedico,
    Long idPaciente,
    
    @NotNull
    LocalDateTime dataHoraAgendamento
) {

}
