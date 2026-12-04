package br.edu.iftm.lermais.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import br.edu.iftm.lermais.model.Livro;
import br.edu.iftm.lermais.repository.LivroRepository;

public class ConsultaController {                   // <== ITEM 1

    @Autowired
    LivroRepository repository;

    @GetMapping("consulta")                          // <== ITEM 2
    public String consulta(Model model) {
        Livro livro = repository.buscarPorId(1);    // <== ITEM 3
        model.addAttribute("obra", livro);          // <== ITEM 4
        return "consulta";
    }
}
