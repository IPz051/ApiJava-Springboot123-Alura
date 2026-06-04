package med.voll.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.dto.medicos.MedicoAtualizacaoDto;
import med.voll.api.dto.medicos.MedicoDetalhamentoDto;
import med.voll.api.dto.medicos.MedicoDto;
import med.voll.api.dto.medicos.MedicoListagemDto;
import med.voll.api.repository.medicoRepository;
import med.voll.api.dominio.Medico;


@RestController
@RequestMapping("/medicos")
@SecurityRequirement(name = "bearer-key")
public class MedicoController {
    @Autowired
    private medicoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<?> cadastrar(@RequestBody @Valid List< MedicoDto> dados, UriComponentsBuilder uriBuilder){
        var medicos = repository.saveAll(dados.stream().map(Medico::new).toList());

        // Uri criado para retornar o cabeçalho Location
        // usando a var medicos criado acima , para obter o id do medico criado
        var uri = uriBuilder.path("/medicos/{id}")
                .buildAndExpand(medicos.get(0).getId())
                .toUri();       

        // Retornando a resposta com o id do medico criado
        // Usando o DTO MedicoDetalhamentoDto para retornar todas as informações do medico após a criação
        return ResponseEntity.created(uri).body(new MedicoDetalhamentoDto(medicos.get(0)));
    }

    @GetMapping
    public ResponseEntity<Page<MedicoListagemDto>> listar(Pageable paginacao){
        return ResponseEntity.ok(repository.findAllByAtivoTrue(paginacao)
            .map(MedicoListagemDto::new));
            
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalhar(@PathVariable Long id){
        var medico = repository.getReferenceById(id);
        // Criou um DTO para retornar todas as informações do medico após a consulta(MedicoDetalhamentoDto)
        return ResponseEntity.ok(new MedicoDetalhamentoDto(medico));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<?> atualizar(@RequestBody @Valid MedicoAtualizacaoDto dados){
        var medico = repository.getReferenceById(dados.id());
        medico.atualizarInformacoes(dados);

        return ResponseEntity.ok(new MedicoDetalhamentoDto(medico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> remover(@PathVariable Long id){
        var medico = repository.getReferenceById(id);
        medico.setAtivo(false);
        repository.save(medico);

        return ResponseEntity.noContent().build();
    }
}
