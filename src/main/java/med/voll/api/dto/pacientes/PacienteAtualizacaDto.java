package med.voll.api.dto.pacientes;

import jakarta.validation.constraints.NotNull;
import med.voll.api.dto.DadosEndereco;

public record PacienteAtualizacaDto(
    @NotNull(message = "Id não pode ser nulo")
    Long id, 
    
    String nome, 
    String email, 
    String telefone, 
    DadosEndereco endereco) {
        

}
