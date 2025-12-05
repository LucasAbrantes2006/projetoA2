package com.seuprojeto.eventos.controller;

import com.seuprojeto.eventos.model.Evento;
import com.seuprojeto.eventos.service.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Evento> criar(@RequestBody Evento e) {
        Evento salvo = service.salvar(e);
        return ResponseEntity.created(URI.create("/api/eventos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Evento> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscar(@PathVariable Long id) {
        Evento e = service.buscarPorId(id);
        return e == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(e);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Evento> atualizar(@PathVariable Long id, @RequestBody Evento e) {
        Evento atualizado = service.atualizar(id, e);
        return atualizado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
