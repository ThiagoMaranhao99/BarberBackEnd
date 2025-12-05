package com.barbearia.agendamento.service;

import com.barbearia.agendamento.model.Agendamento;
import com.barbearia.agendamento.model.StatusAgendamento;
import com.barbearia.agendamento.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;

    public AgendamentoService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public Agendamento criar(Agendamento ag) {
        ag.setStatus(StatusAgendamento.AGENDADO);
        return repository.save(ag);
    }

    public List<Agendamento> listar() {
        return repository.findAll();
    }

    public Agendamento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
    }

    public Agendamento atualizar(Long id, Agendamento novo) {
        Agendamento existente = buscarPorId(id);
        existente.setNomeCliente(novo.getNomeCliente());
        existente.setServico(novo.getServico());
        existente.setDataHora(novo.getDataHora());
        return repository.save(existente);
    }

    public void cancelar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Agendamento não encontrado");
        }
        repository.deleteById(id); // cancelar = remover do banco
    }

    public List<Agendamento> buscarPorData(String data) {

        LocalDate localDate = LocalDate.parse(data);

        LocalDateTime inicio = localDate.atStartOfDay();
        LocalDateTime fim = localDate.atTime(23, 59, 59);

        return repository.findByDataHoraBetween(inicio, fim);
    }
}
