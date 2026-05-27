package med.voll.api.dto.pacientes;

import med.voll.api.dominio.Paciente;

public record PacienteListagemDto(
    Long id,
    String nome,
     String email,
     String cpf) {
     
     public PacienteListagemDto(Paciente paciente) {
        this(
            paciente.getId(),
            paciente.getNome(), 
            paciente.getEmail(), 
            paciente.getCpf());
    }
    
}
