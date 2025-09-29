package com.lab_dev_web.tarefas.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TarefaResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private String status;
    private String observacoes;
    private LocalDateTime dataDeCriacao;
    private LocalDateTime dataDeAtualizacao;
}