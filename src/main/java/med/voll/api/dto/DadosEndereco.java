package med.voll.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DadosEndereco(
    @NotBlank(message = "A rua é obrigatória")
    String rua,

    @NotBlank(message = "O número é obrigatório")
    String numero,
    
    String complemento,
    
    @NotBlank(message = "O bairro é obrigatório")
    String bairro,
    
    @NotBlank(message = "A cidade é obrigatória")
    String cidade,
    
    @NotBlank(message = "O estado é obrigatório")
    String uf,
    
    @NotBlank(message = "O CEP é obrigatório")
    @Pattern(regexp = "\\d{8}", message = "O CEP não é válido")
    String cep
) {

}
