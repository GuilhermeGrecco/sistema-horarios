package com.example.sistemahorarios.repository;

import com.example.sistemahorarios.model.Horario;
import com.example.sistemahorarios.model.Professor;
import com.example.sistemahorarios.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalTime;

public interface HorarioRepository extends JpaRepository<Horario, Long> {

    Horario findByProfessorAndDiaSemanaAndHoraInicio(Professor professor, String diaSemana, LocalTime horaInicio);

    Horario findByTurmaAndDiaSemanaAndHoraInicio(Turma turma, String diaSemana, LocalTime horaInicio);
}