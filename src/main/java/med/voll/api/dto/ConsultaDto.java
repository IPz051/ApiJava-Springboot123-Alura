package med.voll.api.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import med.voll.api.enums.Especialidade;

public record ConsultaDto(
        
     Long idMedico,
     
     @NotNull
     Long idPaciente,

     @NotNull
     @Future
     LocalDateTime dataHora,

     Especialidade especialidade

) {

}
