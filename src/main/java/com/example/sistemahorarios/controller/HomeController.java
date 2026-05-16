package com.example.sistemahorarios.controller;

import com.example.sistemahorarios.repository.DisciplinaRepository;
import com.example.sistemahorarios.repository.HorarioRepository;
import com.example.sistemahorarios.repository.ProfessorRepository;
import com.example.sistemahorarios.repository.TurmaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired private ProfessorRepository professorRepository;
    @Autowired private DisciplinaRepository disciplinaRepository;
    @Autowired private TurmaRepository turmaRepository;
    @Autowired private HorarioRepository horarioRepository;

    // Mapeia a URL raiz (localhost:8080/)
    @GetMapping("/")
    public String index(Model model) {
        // Conta a quantidade de registros no banco e envia para o HTML
        model.addAttribute("totalProfessores", professorRepository.count());
        model.addAttribute("totalDisciplinas", disciplinaRepository.count());
        model.addAttribute("totalTurmas", turmaRepository.count());
        model.addAttribute("totalHorarios", horarioRepository.count());

        return "index";
    }
}