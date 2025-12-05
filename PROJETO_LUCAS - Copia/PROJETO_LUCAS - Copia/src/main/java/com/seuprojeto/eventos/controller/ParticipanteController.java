package com.seuprojeto.eventos.controller;

import com.seuprojeto.eventos.model.Participante;
import com.seuprojeto.eventos.service.ParticipanteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/participantes")
public class ParticipanteController {

    private final ParticipanteService service;

    public ParticipanteController(ParticipanteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Participante> criar(@RequestBody Participante p) {
        Participante salvo = service.salvar(p);
        return ResponseEntity.created(URI.create("/api/participantes/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Participante> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Participante> buscar(@PathVariable Long id) {
        Participante p = service.buscarPorId(id);
        return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Participante> atualizar(@PathVariable Long id, @RequestBody Participante p) {
        Participante atualizado = service.atualizar(id, p);
        return atualizado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
