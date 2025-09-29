package com.lab_dev_web.tarefas.repository;

import com.lab_dev_web.tarefas.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}