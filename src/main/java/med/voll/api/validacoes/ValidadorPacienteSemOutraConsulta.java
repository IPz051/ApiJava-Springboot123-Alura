package med.voll.api.validacoes;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.api.dto.ConsultaDto;
import med.voll.api.execption.ValidacaoException;
import med.voll.api.repository.consultaRepository;

@Component
public class ValidadorPacienteSemOutraConsulta implements ValidadorAgendamentoDeConsulta {

    @Autowired
    private consultaRepository repository;

    public void validar(ConsultaDto dto) {
        var primeiroHorario = dto.dataHora().withHour(0).withMinute(0).withSecond(0);
        var ultimoHorario = dto.dataHora().withHour(23).withMinute(59).withSecond(59);
        var pacientePossuiOutraConsultaNoMesmoHorario = repository.existsByPacienteIdAndDataBetween(dto.idPaciente(), primeiroHorario, ultimoHorario);
        if (pacientePossuiOutraConsultaNoMesmoHorario) {
            throw new ValidacaoException("Paciente já possui uma consulta no mesmo horário");
        }
    }
}
