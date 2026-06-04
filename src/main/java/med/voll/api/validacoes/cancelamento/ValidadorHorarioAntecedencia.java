package med.voll.api.validacoes.cancelamento;

import med.voll.api.dto.CancelamentoDto;
import med.voll.api.repository.consultaRepository;
import med.voll.api.execption.ValidacaoException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component("validadorHorarioAntecedenciaCancelamento")
public class ValidadorHorarioAntecedencia implements ValidadorCancelamentoDeConsulta {

    @Autowired
    private consultaRepository repository;

    @Override
    public void validar(CancelamentoDto dto) {
        var consulta = repository.getReferenceById(dto.idConsulta());
        var agora = LocalDateTime.now();
        var diferencaEmHoras = Duration.between(agora, consulta.getData()).toHours();

        if (diferencaEmHoras < 24) {
            throw new ValidacaoException("Consulta somente pode ser cancelada com antecedência mínima de 24h!");
        }
    }
}
