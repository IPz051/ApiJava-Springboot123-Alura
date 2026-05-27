package med.voll.api.dto.pacientes;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.dto.DadosEndereco;

public record PacienteDto(


    @NotBlank(message = "O nome é obrigatório")
    String nome, 

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email não é válido")
    String email, 

    @NotBlank(message = "O telefone é obrigatório")
    @Pattern(regexp = "\\d{10}", message = "O telefone não é válido")
    String telefone, 

    @NotBlank(message = "O CPF é obrigatório")
    @Pattern(regexp = "\\d{3}\\.?\\d{3}\\.?\\d{3}\\-?\\d{2}", message = "O CPF não é válido")
    String cpf, 

    @NotNull
    @Valid
    DadosEndereco endereco) {

}
