package com.example.sistemahorarios.controller;

import com.example.sistemahorarios.model.Horario;
import com.example.sistemahorarios.repository.HorarioRepository;
import com.example.sistemahorarios.repository.ProfessorRepository;
import com.example.sistemahorarios.repository.DisciplinaRepository;
import com.example.sistemahorarios.repository.TurmaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/horarios")
public class HorarioController {

    @Autowired private HorarioRepository horarioRepository;
    @Autowired private ProfessorRepository professorRepository;
    @Autowired private DisciplinaRepository disciplinaRepository;
    @Autowired private TurmaRepository turmaRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("horarios", horarioRepository.findAll());
        return "horarios/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("horario", new Horario());
        // Enviando as listas para preencher os 'selects' do HTML
        model.addAttribute("professores", professorRepository.findAll());
        model.addAttribute("disciplinas", disciplinaRepository.findAll());
        model.addAttribute("turmas", turmaRepository.findAll());
        return "horarios/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("horario") Horario horario, Model model) {

        //Verifica se o Professor já tem aula nesse dia e hora
        Horario conflitoProf = horarioRepository.findByProfessorAndDiaSemanaAndHoraInicio(
                horario.getProfessor(), horario.getDiaSemana(), horario.getHoraInicio());

        if (conflitoProf != null && !conflitoProf.getId().equals(horario.getId())) {
            model.addAttribute("erro", "ERRO: Este professor já tem aula neste dia e horário!");
            recarregarListas(model); // Recarrega os dados pro formulário não quebrar
            return "horarios/formulario";
        }

        //Verifica se a Turma já tem aula nesse dia e hora
        Horario conflitoTurma = horarioRepository.findByTurmaAndDiaSemanaAndHoraInicio(
                horario.getTurma(), horario.getDiaSemana(), horario.getHoraInicio());

        if (conflitoTurma != null && !conflitoTurma.getId().equals(horario.getId())) {
            model.addAttribute("erro", "ERRO: Esta turma já tem aula neste dia e horário!");
            recarregarListas(model);
            return "horarios/formulario";
        }

        horarioRepository.save(horario);
        return "redirect:/horarios";
    }

    private void recarregarListas(Model model) {
        model.addAttribute("professores", professorRepository.findAll());
        model.addAttribute("disciplinas", disciplinaRepository.findAll());
        model.addAttribute("turmas", turmaRepository.findAll());
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Horario horario = horarioRepository.findById(id).orElseThrow();
        model.addAttribute("horario", horario);
        // Enviando as listas novamente para a edição
        model.addAttribute("professores", professorRepository.findAll());
        model.addAttribute("disciplinas", disciplinaRepository.findAll());
        model.addAttribute("turmas", turmaRepository.findAll());
        return "horarios/formulario";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id) {
        horarioRepository.deleteById(id);
        return "redirect:/horarios";
    }
}