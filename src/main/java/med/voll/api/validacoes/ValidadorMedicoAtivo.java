package med.voll.api.validacoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.api.dto.ConsultaDto;
import med.voll.api.execption.ValidacaoException;
import med.voll.api.repository.medicoRepository;

@Component
public class ValidadorMedicoAtivo implements ValidadorAgendamentoDeConsulta {
    
    @Autowired
    private medicoRepository repository;

    public void validar(ConsultaDto dto) {
    if(dto.idMedico()==null)
    {
        return;
    }
    var medicoEstaAtivo = repository.existsById(dto.idMedico());
    if(!medicoEstaAtivo) {
        throw new ValidacaoException("Médico não está mais ativo");
    }

}}
