package med.voll.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.service.ConsultasService;
import med.voll.api.dto.ConsultaDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import med.voll.api.dto.AgendamentoDto;
import med.voll.api.dto.CancelamentoDto;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    @Autowired
    private ConsultasService consultasService;

    @PostMapping
    @Transactional
    public ResponseEntity<?> agendar(@RequestBody @Valid ConsultaDto dto) {
        var consulta = consultasService.agendar(dto);
        return ResponseEntity.ok(new AgendamentoDto(consulta));
        
    }
    
    @DeleteMapping
    @Transactional
    public ResponseEntity<?> cancelar(@RequestBody @Valid CancelamentoDto dto) {
        consultasService.cancelar(dto);
        return ResponseEntity.noContent().build();
    }

}
