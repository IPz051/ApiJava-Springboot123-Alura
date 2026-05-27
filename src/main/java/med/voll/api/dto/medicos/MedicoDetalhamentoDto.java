package med.voll.api.dto.medicos;

import med.voll.api.dominio.Endereco;
import med.voll.api.dominio.Medico;
import med.voll.api.enums.Especialidade;


// DTO para receber todas as informações dos medicos depois de atualizados
// Usado para retornar todas as informações do medico após a atualização

public record MedicoDetalhamentoDto(
    Long id,
    String nome,
    String email,
    String crm,
    String telefone,
    Especialidade especialidade,
    Endereco endereco
) {

    public MedicoDetalhamentoDto(Medico medico){
        this(medico.getId(), 
        medico.getNome(), 
        medico.getEmail(), 
        medico.getCrm(), 
        medico.getTelefone(), 
        medico.getEspecialidade(), 
        medico.getEndereco());
    }
}
