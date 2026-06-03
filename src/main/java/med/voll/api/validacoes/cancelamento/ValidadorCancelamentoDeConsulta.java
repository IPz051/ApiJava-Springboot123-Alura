package med.voll.api.validacoes.cancelamento;

import med.voll.api.dto.CancelamentoDto;

public interface ValidadorCancelamentoDeConsulta {
    void validar(CancelamentoDto dto);
}
