package med.voll.api.dto.medicos;

import jakarta.validation.constraints.NotNull;
import med.voll.api.dto.DadosEndereco;

public record MedicoAtualizacaoDto(

    @NotNull(message = "Id não pode ser nulo")
    Long id,
    String nome,
    String telefone,
    String email,
    DadosEndereco endereco
){

}


