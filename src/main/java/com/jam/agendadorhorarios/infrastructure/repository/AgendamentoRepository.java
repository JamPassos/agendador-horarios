package com.jam.agendadorhorarios.infrastructure.repository;

import com.jam.agendadorhorarios.infrastructure.entity.Agendamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    List<Agendamento> findByServicoAndDataHoraAgendamentoBetween(String servico,
                                                                 LocalDateTime dataHoraInicio,
                                                                 LocalDateTime dataHoraFinal);

    @Transactional
    void deleteByDataHoraAgendamentoAndServico(LocalDateTime dataHoraAgendamento, String cliente);

    List<Agendamento> findByDataHoraAgendamentoBetween(LocalDateTime dataHoraInicial,
                                                       LocalDateTime dataHoraFinal);

    Agendamento findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);
}