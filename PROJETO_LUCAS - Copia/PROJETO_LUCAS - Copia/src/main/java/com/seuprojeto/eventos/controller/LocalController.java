package com.seuprojeto.eventos.controller;

import com.seuprojeto.eventos.model.Local;
import com.seuprojeto.eventos.service.LocalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/locais")
public class LocalController {

    private final LocalService service;

    public LocalController(LocalService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Local> criar(@RequestBody Local l) {
        Local salvo = service.salvar(l);
        return ResponseEntity.created(URI.create("/api/locais/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Local> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Local> buscar(@PathVariable Long id) {
        Local l = service.buscarPorId(id);
        return l == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(l);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Local> atualizar(@PathVariable Long id, @RequestBody Local l) {
        Local atualizado = service.atualizar(id, l);
        return atualizado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
