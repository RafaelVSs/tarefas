package com.lab_dev_web.tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TarefaDTO {

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    private String descricao;

    @NotBlank(message = "O status é obrigatório.")
    private String status;

    private String observacoes;
}