package med.voll.api.validacoes;

import med.voll.api.dto.ConsultaDto;

public interface ValidadorAgendamentoDeConsulta {
    void validar(ConsultaDto dto);
}
