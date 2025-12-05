package com.seuprojeto.eventos.service;

import com.seuprojeto.eventos.model.Evento;
import com.seuprojeto.eventos.model.Local;
import com.seuprojeto.eventos.model.Participante;
import com.seuprojeto.eventos.repository.EventoRepository;
import com.seuprojeto.eventos.repository.LocalRepository;
import com.seuprojeto.eventos.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final LocalRepository localRepository;
    private final ParticipanteRepository participanteRepository;

    public EventoService(EventoRepository eventoRepository,
                         LocalRepository localRepository,
                         ParticipanteRepository participanteRepository) {
        this.eventoRepository = eventoRepository;
        this.localRepository = localRepository;
        this.participanteRepository = participanteRepository;
    }

    public Evento salvar(Evento evento) {

        // valida local
        Local local = localRepository.findById(evento.getLocal().getId())
                .orElseThrow(() -> new RuntimeException("Local não encontrado"));

        evento.setLocal(local);

        // valida participantes
        List<Participante> participantes = evento.getParticipantes().stream()
                .map(p -> participanteRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Participante não encontrado")))
                .toList();

        evento.setParticipantes(participantes);

        return eventoRepository.save(evento);
    }

    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    public Evento buscarPorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public Evento atualizar(Long id, Evento novo) {
        Evento existente = buscarPorId(id);

        existente.setNome(novo.getNome());
        existente.setDescricao(novo.getDescricao());
        existente.setData(novo.getData());

        // valida local
        Local local = localRepository.findById(novo.getLocal().getId())
                .orElseThrow(() -> new RuntimeException("Local não encontrado"));
        existente.setLocal(local);

        // valida participantes
        List<Participante> participantes = novo.getParticipantes().stream()
                .map(p -> participanteRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Participante não encontrado")))
                .toList();
        existente.setParticipantes(participantes);

        return eventoRepository.save(existente);
    }

    public void deletar(Long id) {
        eventoRepository.deleteById(id);
    }
}
