package med.voll.api.validacoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.api.dto.ConsultaDto;
import med.voll.api.execption.ValidacaoException;
import med.voll.api.repository.pacienteRepository;

@Component
public class ValidadorPacienteAtivo implements ValidadorAgendamentoDeConsulta {
    
    @Autowired
    private pacienteRepository repository;

    public void validar(ConsultaDto dto) {
    if(dto.idPaciente()==null)
    {
        return;
    }
    var pacienteEstaAtivo = repository.existsById(dto.idPaciente());
    if(!pacienteEstaAtivo) {
        throw new ValidacaoException("Paciente não está mais ativo");   
    }

}}
