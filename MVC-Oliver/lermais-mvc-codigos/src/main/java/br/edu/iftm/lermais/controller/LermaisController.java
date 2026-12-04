package br.edu.iftm.lermais.controller;

import br.edu.iftm.lermais.model.Livro;
import br.edu.iftm.lermais.repository.LivroRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Controller
public class LermaisController {

    private final LivroRepository livroRepository;

    public LermaisController(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    @GetMapping("/livro_NN")
    public String livro(Model model) {
        int seuId = 100 + 10; // ajuste conforme seu NN
        Livro livro = livroRepository.buscarPorId(seuId);
        int qtdLivrosAutor = livroRepository.contarLivrosDoAutor(livro.getAutor().getId());

        model.addAttribute("titulo", livro.getTitulo());
        model.addAttribute("genero", livro.getGenero());
        model.addAttribute("paginas", livro.getPaginas());
        model.addAttribute("autorNome", livro.getAutor().getNome());
        model.addAttribute("autorNacionalidade", livro.getAutor().getNacionalidade());
        model.addAttribute("qtdLivrosAutor", qtdLivrosAutor);
        return "livro";
    }

    @GetMapping("/resumo_NN")
    public String resumo(Model model) {
        int totalLivros = livroRepository.contarLivros();
        double media = livroRepository.mediaPaginas();
        String mediaFormatada = String.format(Locale.US, "%.2f", media);
        String dataHoraFormatada = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        model.addAttribute("totalLivros", totalLivros);
        model.addAttribute("mediaPaginas", mediaFormatada);
        model.addAttribute("dataHora", dataHoraFormatada);
        return "resumo";
    }
}
