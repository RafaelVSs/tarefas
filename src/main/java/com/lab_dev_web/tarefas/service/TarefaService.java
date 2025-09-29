package com.lab_dev_web.tarefas.service;

import com.lab_dev_web.tarefas.dto.TarefaDTO;
import com.lab_dev_web.tarefas.dto.TarefaMapper;
import com.lab_dev_web.tarefas.dto.TarefaResponseDTO;
import com.lab_dev_web.tarefas.entity.Tarefa;
import com.lab_dev_web.tarefas.repository.TarefaRepository;
import jakarta.persistence.EntityNotFoundException; // Exceção padrão do Jakarta Persistence
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Anotação do Lombok que cria o construtor para campos 'final'
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final TarefaMapper tarefaMapper;

    public TarefaResponseDTO criarTarefa(TarefaDTO dto) {
        Tarefa novaTarefa = tarefaMapper.toEntity(dto);
        Tarefa tarefaSalva = tarefaRepository.save(novaTarefa);

        return tarefaMapper.toResponseDTO(tarefaSalva);
    }

    public TarefaResponseDTO buscarPorId(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada com o ID: " + id));

        return tarefaMapper.toResponseDTO(tarefa);
    }

    public List<TarefaResponseDTO> listarTodas() {
        return tarefaRepository.findAll()
                .stream()
                .map(tarefaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public TarefaResponseDTO atualizarTarefa(Long id, TarefaDTO dto) {
        Tarefa tarefaExistente = tarefaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada para atualização com o ID: " + id));

        tarefaExistente.setNome(dto.getNome());
        tarefaExistente.setDescricao(dto.getDescricao());
        tarefaExistente.setStatus(dto.getStatus());
        tarefaExistente.setObservacoes(dto.getObservacoes());

        Tarefa tarefaAtualizada = tarefaRepository.save(tarefaExistente);

        return tarefaMapper.toResponseDTO(tarefaAtualizada);
    }

    public void deletarTarefa(Long id) {

        if (!tarefaRepository.existsById(id)) {
            throw new EntityNotFoundException("Tarefa não encontrada para deleção com o ID: " + id);
        }

        tarefaRepository.deleteById(id);
    }
}