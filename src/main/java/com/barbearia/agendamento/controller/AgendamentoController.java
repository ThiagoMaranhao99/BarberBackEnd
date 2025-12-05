package com.barbearia.agendamento.controller;

import com.barbearia.agendamento.model.Agendamento;
import com.barbearia.agendamento.service.AgendamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    // Criar agendamento
    @PostMapping
    public Agendamento criar(@RequestBody Agendamento ag) {
        return service.criar(ag);
    }

    // Listar todos
    @GetMapping
    public List<Agendamento> listar() {
        return service.listar();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Agendamento buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Buscar horários ocupados por data
    @GetMapping("/ocupados")
    public List<Agendamento> horariosOcupados(@RequestParam String data) {
        return service.buscarPorData(data);
    }

    // Atualizar agendamento
    @PutMapping("/{id}")
    public Agendamento atualizar(@PathVariable Long id, @RequestBody Agendamento ag) {
        return service.atualizar(id, ag);
    }

    // Cancelar agendamento (apenas remove)
    @DeleteMapping("/{id}")
    public String cancelar(@PathVariable Long id) {
        service.cancelar(id);
        return "Agendamento cancelado com sucesso!";
    }
}
