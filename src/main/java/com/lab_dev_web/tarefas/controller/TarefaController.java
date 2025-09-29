package com.lab_dev_web.tarefas.controller;

import com.lab_dev_web.tarefas.dto.TarefaDTO;
import com.lab_dev_web.tarefas.dto.TarefaResponseDTO;
import com.lab_dev_web.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
@RequiredArgsConstructor
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaResponseDTO> criarTarefa(@Valid @RequestBody TarefaDTO tarefaDTO) {
        TarefaResponseDTO novaTarefa = tarefaService.criarTarefa(tarefaDTO);
        return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED); // Retorna 201 Created
    }

    @GetMapping
    public ResponseEntity<List<TarefaResponseDTO>> listarTodasTarefas() {
        List<TarefaResponseDTO> tarefas = tarefaService.listarTodas();
        return ResponseEntity.ok(tarefas); // Retorna 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> buscarTarefaPorId(@PathVariable Long id) {
        TarefaResponseDTO tarefa = tarefaService.buscarPorId(id);
        return ResponseEntity.ok(tarefa); // Retorna 200 OK
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(@PathVariable Long id, @Valid @RequestBody TarefaDTO tarefaDTO) {
        TarefaResponseDTO tarefaAtualizada = tarefaService.atualizarTarefa(id, tarefaDTO);
        return ResponseEntity.ok(tarefaAtualizada); // Retorna 200 OK
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        tarefaService.deletarTarefa(id);
        return ResponseEntity.noContent().build();
    }
}