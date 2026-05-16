package com.example.sistemahorarios.repository;

import com.example.sistemahorarios.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}