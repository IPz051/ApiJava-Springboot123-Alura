package med.voll.api.dto.pacientes;

import med.voll.api.dominio.Endereco;
import med.voll.api.dominio.Paciente;

public record PacienteDetalhamentoDto(
    Long id,
    String nome,
    String email,
    String telefone,
    String cpf,
    Endereco endereco
) {
    public PacienteDetalhamentoDto(Paciente paciente){
        this(paciente.getId(), 
        paciente.getNome(), 
        paciente.getEmail(), 
        paciente.getTelefone(), 
        paciente.getCpf(), 
        paciente.getEndereco());
    }
}
