package med.voll.api.validacoes;

import java.time.DayOfWeek;

import med.voll.api.dto.ConsultaDto;
import med.voll.api.execption.ValidacaoException;

import org.springframework.stereotype.Component;

@Component
public class ValidadorHorarioFuncionamentoClinica implements ValidadorAgendamentoDeConsulta {

    public void validar(ConsultaDto dto) {

        var dataConsulta = dto.dataHora();
        var domingo = dataConsulta.getDayOfWeek() == DayOfWeek.SUNDAY;
        var antesDaAberturaDaClinica = dataConsulta.getHour() < 7;
        var depoisDaFechamentoDaClinica = dataConsulta.getHour() > 18;

        if(domingo || antesDaAberturaDaClinica || depoisDaFechamentoDaClinica) {
            throw new ValidacaoException("Horário não está dentro do horário de funcionamento da clínica");
        }
    }

}
