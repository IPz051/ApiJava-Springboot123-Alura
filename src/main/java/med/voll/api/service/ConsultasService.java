package med.voll.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.Valid;
import med.voll.api.dominio.Medico;
import med.voll.api.dominio.consulta.Consulta;
import med.voll.api.dto.CancelamentoDto;
import med.voll.api.dto.ConsultaDto;
import med.voll.api.enums.motivoCancelamento;
import med.voll.api.execption.ValidacaoException;
import med.voll.api.repository.consultaRepository;
import med.voll.api.repository.medicoRepository;
import med.voll.api.repository.pacienteRepository;

@Service
public class ConsultasService {

    @Autowired
    private consultaRepository consultaRepository;

    @Autowired
    private medicoRepository medicoRepository;

    @Autowired
    private pacienteRepository pacienteRepository;

    public void agendar(@Valid ConsultaDto dto) {

        if(!pacienteRepository.existsById(dto.idPaciente())){
            throw new ValidacaoException("Paciente não encontrado");
        }
        if(dto.idMedico() != null && !medicoRepository.existsById(dto.idMedico())){ 
            throw new ValidacaoException("Médico não encontrado");
        }
        var paciente = pacienteRepository.getReferenceById(dto.idPaciente());
        var medico = escolherMedico(dto);
        var consulta = new Consulta(null, medico, paciente, dto.dataHora(), null);
        consultaRepository.save(consulta);
    }
    public void cancelar(CancelamentoDto dto) {
    if (!consultaRepository.existsById(dto.idConsulta())) {
        throw new ValidacaoException("Id da consulta informado não existe!");
    }

    var consulta = consultaRepository.getReferenceById(dto.idConsulta());
    consulta.cancelar(motivoCancelamento.valueOf(dto.motivo()));
    consultaRepository.save(consulta);
}

    private Medico escolherMedico(ConsultaDto dto) {
        if(dto.idMedico() != null){
            return medicoRepository.getReferenceById(dto.idMedico());
        }
        if(dto.especialidade() == null){
            throw new ValidacaoException("Especialidade é obrigatório quando médico não for escolhido");
        }
        return medicoRepository.escolherMedicoAleatorioLivreNaData(dto.especialidade(), dto.dataHora());
    }
}
