package com.seuprojeto.eventos.service;

import com.seuprojeto.eventos.model.Local;
import com.seuprojeto.eventos.repository.LocalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocalService {

    private final LocalRepository localRepository;

    public LocalService(LocalRepository localRepository) {
        this.localRepository = localRepository;
    }

    public Local salvar(Local local) {
        return localRepository.save(local);
    }

    public List<Local> listarTodos() {
        return localRepository.findAll();
    }

    public Local buscarPorId(Long id) {
        return localRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Local não encontrado"));
    }

    public Local atualizar(Long id, Local novo) {
        Local existente = buscarPorId(id);
        existente.setNome(novo.getNome());
        existente.setEndereco(novo.getEndereco());
        existente.setCapacidade(novo.getCapacidade());
        return localRepository.save(existente);
    }

    public void deletar(Long id) {
        localRepository.deleteById(id);
    }
}
