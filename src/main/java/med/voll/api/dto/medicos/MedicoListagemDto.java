package med.voll.api.dto.medicos;

import med.voll.api.dominio.Medico;
import med.voll.api.enums.Especialidade;

public record MedicoListagemDto(
        Long id,
        String nome,
        String email,
        String crm,
        Especialidade especialidade) {

    public MedicoListagemDto(Medico medico) {
        this(
                medico.getId(),
                medico.getNome(),
                medico.getEmail(),
                medico.getCrm(),
                medico.getEspecialidade());
    }
}
