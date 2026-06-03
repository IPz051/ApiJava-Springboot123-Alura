package med.voll.api.validacoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.api.dto.ConsultaDto;
import med.voll.api.execption.ValidacaoException;
import med.voll.api.repository.consultaRepository;

@Component
public class ValidadorMedicoComOutraConsulta implements ValidadorAgendamentoDeConsulta {

    @Autowired
    private consultaRepository repository;

    public void validar(ConsultaDto dto) {
        var medicoPossuiOutraConsultaNoMesmoHorario = repository.existsByMedicoIdAndData(dto.idMedico(), dto.dataHora());
        if (medicoPossuiOutraConsultaNoMesmoHorario) {
            throw new ValidacaoException("Médico já possui uma consulta no mesmo horário");
        }
    }

}
