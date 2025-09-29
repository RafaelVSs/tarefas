package com.lab_dev_web.tarefas.service;

import com.lab_dev_web.tarefas.dto.TarefaDTO;
import com.lab_dev_web.tarefas.dto.TarefaMapper;
import com.lab_dev_web.tarefas.dto.TarefaResponseDTO;
import com.lab_dev_web.tarefas.entity.Tarefa;
import com.lab_dev_web.tarefas.repository.TarefaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
public class TarefaServiceTest {

    private TarefaService tarefaService;

    @MockBean
    private TarefaRepository tarefaRepository;

    @MockBean
    private TarefaMapper tarefaMapper;

    @BeforeEach
    public void setUp() {

        tarefaService = new TarefaService(tarefaRepository, tarefaMapper);
    }

    @Test
    public void deveCriarTarefaComSucesso() {
        // Cenário (Arrange)
        TarefaDTO dto = new TarefaDTO();
        Tarefa tarefaSemId = new Tarefa();
        Tarefa tarefaComId = new Tarefa();
        tarefaComId.setId(1L);
        TarefaResponseDTO responseDTO = new TarefaResponseDTO();
        responseDTO.setId(1L);

        when(tarefaMapper.toEntity(any(TarefaDTO.class))).thenReturn(tarefaSemId);
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefaComId);
        when(tarefaMapper.toResponseDTO(any(Tarefa.class))).thenReturn(responseDTO);

        TarefaResponseDTO resultado = tarefaService.criarTarefa(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    public void deveBuscarTarefaPorIdComSucesso() {
        Long id = 1L;
        Tarefa tarefaEncontrada = new Tarefa();
        tarefaEncontrada.setId(id);
        TarefaResponseDTO responseDTO = new TarefaResponseDTO();
        responseDTO.setId(id);

        when(tarefaRepository.findById(id)).thenReturn(Optional.of(tarefaEncontrada));
        when(tarefaMapper.toResponseDTO(tarefaEncontrada)).thenReturn(responseDTO);

        TarefaResponseDTO resultado = tarefaService.buscarPorId(id);

        assertNotNull(resultado);
        assertEquals(id, resultado.getId());
    }

    @Test
    public void deveLancarErroAoBuscarTarefaComIdInexistente() {

        Long idInexistente = 99L;
        when(tarefaRepository.findById(idInexistente)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> {
            tarefaService.buscarPorId(idInexistente);
        });
    }

    @Test
    public void deveListarTodasAsTarefas() {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        List<Tarefa> listaDeTarefas = Collections.singletonList(tarefa);

        TarefaResponseDTO responseDTO = new TarefaResponseDTO();
        responseDTO.setId(1L);

        when(tarefaRepository.findAll()).thenReturn(listaDeTarefas);
        when(tarefaMapper.toResponseDTO(any(Tarefa.class))).thenReturn(responseDTO);

        List<TarefaResponseDTO> resultado = tarefaService.listarTodas();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(1L, resultado.get(0).getId());
    }

    @Test
    public void deveAtualizarTarefaComSucesso() {
        Long id = 1L;
        TarefaDTO dto = new TarefaDTO();
        dto.setNome("Nome Atualizado");

        Tarefa tarefaExistente = new Tarefa();
        tarefaExistente.setId(id);
        tarefaExistente.setNome("Nome Antigo");

        TarefaResponseDTO responseDTO = new TarefaResponseDTO();
        responseDTO.setId(id);
        responseDTO.setNome("Nome Atualizado");

        when(tarefaRepository.findById(id)).thenReturn(Optional.of(tarefaExistente));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefaExistente); // O save retorna a entidade atualizada
        when(tarefaMapper.toResponseDTO(tarefaExistente)).thenReturn(responseDTO);

        TarefaResponseDTO resultado = tarefaService.atualizarTarefa(id, dto);

        assertNotNull(resultado);
        assertEquals(id, resultado.getId());
        assertEquals("Nome Atualizado", resultado.getNome());
    }

    @Test
    public void deveLancarErroAoTentarAtualizarTarefaInexistente() {
        Long idInexistente = 99L;
        TarefaDTO dto = new TarefaDTO();
        when(tarefaRepository.findById(idInexistente)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> {
            tarefaService.atualizarTarefa(idInexistente, dto);
        });

        Mockito.verify(tarefaRepository, never()).save(any(Tarefa.class));
    }

    @Test
    public void deveDeletarTarefaComSucesso() {
        Long id = 1L;
        when(tarefaRepository.existsById(id)).thenReturn(true);

        Mockito.doNothing().when(tarefaRepository).deleteById(id);

        tarefaService.deletarTarefa(id);

        Mockito.verify(tarefaRepository, times(1)).deleteById(id);
    }

    @Test
    public void deveLancarErroAoTentarDeletarTarefaInexistente() {
        Long idInexistente = 99L;
        when(tarefaRepository.existsById(idInexistente)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> {
            tarefaService.deletarTarefa(idInexistente);
        });

        Mockito.verify(tarefaRepository, never()).deleteById(idInexistente);
    }
}