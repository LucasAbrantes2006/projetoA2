package com.seuprojeto.eventos.service;

import com.seuprojeto.eventos.model.Participante;
import com.seuprojeto.eventos.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;

    public ParticipanteService(ParticipanteRepository participanteRepository) {
        this.participanteRepository = participanteRepository;
    }

    public Participante salvar(Participante participante) {
        return participanteRepository.save(participante);
    }

    public List<Participante> listarTodos() {
        return participanteRepository.findAll();
    }

    public Participante buscarPorId(Long id) {
        return participanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participante não encontrado"));
    }

    public Participante atualizar(Long id, Participante novo) {
        Participante existente = buscarPorId(id);
        existente.setNome(novo.getNome());
        existente.setEmail(novo.getEmail());
        existente.setTelefone(novo.getTelefone());
        return participanteRepository.save(existente);
    }

    public void deletar(Long id) {
        participanteRepository.deleteById(id);
    }
}
