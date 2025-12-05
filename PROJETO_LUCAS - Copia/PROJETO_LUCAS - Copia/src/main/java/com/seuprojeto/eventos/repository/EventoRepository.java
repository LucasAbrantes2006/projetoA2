package com.seuprojeto.eventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seuprojeto.eventos.model.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> { }
