package med.voll.api.dto;

import jakarta.validation.constraints.NotNull;

public record CancelamentoDto(

     @NotNull
     Long idConsulta,

     @NotNull
     String motivo

) {

}
