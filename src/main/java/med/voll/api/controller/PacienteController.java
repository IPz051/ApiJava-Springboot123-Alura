package med.voll.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.repository.pacienteRepository;
import med.voll.api.dominio.Paciente;
import med.voll.api.dto.pacientes.PacienteAtualizacaDto;
import med.voll.api.dto.pacientes.PacienteDetalhamentoDto;
import med.voll.api.dto.pacientes.PacienteDto;
import med.voll.api.dto.pacientes.PacienteListagemDto;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    @Autowired
    private pacienteRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<?> cadastrar(@RequestBody List<PacienteDto> dados, UriComponentsBuilder uriBuilder) {
        var pacientes = repository.saveAll(dados.stream().map(Paciente::new).toList());

        var uri = uriBuilder.path("/pacientes/{id}")
                .buildAndExpand(pacientes.get(0).getId())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @GetMapping
    public ResponseEntity<Page<PacienteListagemDto>> listar(Pageable paginacao) {
        return ResponseEntity.ok(repository.findAll(paginacao)
                .map(PacienteListagemDto::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalhar(@PathVariable Long id) {
        var paciente = repository.getReferenceById(id);
        return ResponseEntity.ok(new PacienteDetalhamentoDto(paciente));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<?> atualizar(@RequestBody @Valid PacienteAtualizacaDto dados) {
        var paciente = repository.getReferenceById(dados.id());
        paciente.atualizarInformacoes(dados);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> remover(@PathVariable Long id) {
        var paciente = repository.getReferenceById(id);
        paciente.setAtivo(false);
        repository.save(paciente);

        return ResponseEntity.noContent().build();
    }

}
