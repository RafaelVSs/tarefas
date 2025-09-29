package com.lab_dev_web.tarefas.dto;

import com.lab_dev_web.tarefas.entity.Tarefa;
import org.springframework.stereotype.Component;

@Component
public class TarefaMapper {

    public Tarefa toEntity(TarefaDTO dto) {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome(dto.getNome());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setStatus(dto.getStatus());
        tarefa.setObservacoes(dto.getObservacoes());
        return tarefa;
    }

    public TarefaResponseDTO toResponseDTO(Tarefa entity) {
        TarefaResponseDTO responseDTO = new TarefaResponseDTO();
        responseDTO.setId(entity.getId());
        responseDTO.setNome(entity.getNome());
        responseDTO.setDescricao(entity.getDescricao());
        responseDTO.setStatus(entity.getStatus());
        responseDTO.setObservacoes(entity.getObservacoes());
        responseDTO.setDataDeCriacao(entity.getDataDeCriacao());
        responseDTO.setDataDeAtualizacao(entity.getDataDeAtualizacao());
        return responseDTO;
    }
}
