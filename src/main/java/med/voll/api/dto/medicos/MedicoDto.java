package med.voll.api.dto.medicos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.dto.DadosEndereco;
import med.voll.api.enums.Especialidade;

public record MedicoDto(
    @NotBlank(message = "O nome é obrigatório")
    String nome,

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email não é válido")
    String email,

    @NotBlank(message = "O telefone é obrigatório")
    String telefone,

    @NotBlank(message = "O CRM é obrigatório")
    @Pattern(regexp = "\\d{4,6}", message = "O CRM não é válido")
    String crm,

    @NotNull(message = "A especialidade é obrigatória")
    Especialidade especialidade,

    @NotNull(message = "O endereço é obrigatório")
    @Valid
    DadosEndereco endereco
) {

}
