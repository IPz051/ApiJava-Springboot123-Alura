package med.voll.api.validacoes;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import med.voll.api.dto.ConsultaDto;
import med.voll.api.execption.ValidacaoException;

@Component("validadorHorarioAntecedencia")
public class ValidadorHorarioAntecedencia implements ValidadorAgendamentoDeConsulta {

       public void validar(ConsultaDto dto) {

        var dataConsulta = dto.dataHora();
        var agora = LocalDateTime.now();
        var diferencaEmMinutos = Duration.between(agora, dataConsulta).toMinutes();

        if(diferencaEmMinutos < 30) {
            throw new ValidacaoException(
            "Horário não está dentro do horário de antecedência. Precisa ser marcado pelo menos 30 minutos antes da consulta");
        }
       }

}
