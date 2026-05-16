package com.example.sistemahorarios.controller;

import com.example.sistemahorarios.model.Professor;
import com.example.sistemahorarios.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/professores")
public class ProfessorController {

    @Autowired
    private ProfessorRepository professorRepository;

    //Lista todos os professores
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("professores", professorRepository.findAll());
        return "professores/lista";
    }

    //Abre a tela de cadastro vazia
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("professor", new Professor());
        return "professores/formulario";
    }

    //Salva no banco de dados
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("professor") Professor professor) {
        professorRepository.save(professor);
        return "redirect:/professores";
    }

    //Abre a tela de edição com os dados preenchidos
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("professor", professor);
        return "professores/formulario";
    }

    //Exclui o professor
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id) {
        professorRepository.deleteById(id);
        return "redirect:/professores";
    }
}