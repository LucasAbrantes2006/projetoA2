package com.seuprojeto.eventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seuprojeto.eventos.model.Local;

public interface LocalRepository extends JpaRepository<Local, Long> { }
