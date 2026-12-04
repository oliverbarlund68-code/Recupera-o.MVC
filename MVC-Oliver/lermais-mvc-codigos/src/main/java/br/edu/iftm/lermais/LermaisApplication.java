package br.edu.iftm.lermais;

import br.edu.iftm.lermais.model.Autor;
import br.edu.iftm.lermais.model.Livro;
import br.edu.iftm.lermais.repository.AutorRepository;
import br.edu.iftm.lermais.repository.LivroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LermaisApplication implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;

    public LermaisApplication(AutorRepository autorRepository, LivroRepository livroRepository) {
        this.autorRepository = autorRepository;
        this.livroRepository = livroRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(LermaisApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Substitua SEU_ID por (100 + NN), SEU_NOME pelo seu primeiro nome e NN pelo seu numero
        int seuId = 100 + 10; // ajuste NN conforme sua matricula
        String seuNome = "SEU_PRIMEIRO_NOME";
        int nn = 10; // ajuste NN conforme sua matricula

        Autor helena = new Autor(1, "Helena Duarte", "brasileira");
        Autor jorge = new Autor(2, "Jorge Matos", "portuguesa");
        Autor meuAutor = new Autor(seuId, seuNome, "brasileira");

        autorRepository.salvar(helena);
        autorRepository.salvar(jorge);
        autorRepository.salvar(meuAutor);

        Livro marDeVidro = new Livro(2, "Mar de Vidro", "ficcao", 320, helena);
        Livro ultimoTrem = new Livro(3, "O Ultimo Trem", "romance", 185, jorge);
        Livro cartasDoSul = new Livro(4, "Cartas do Sul", "poesia", 96, jorge);
        Livro meuLivro = new Livro(seuId, "Livro_" + nn, "romance", seuId, meuAutor);

        livroRepository.salvar(marDeVidro);
        livroRepository.salvar(ultimoTrem);
        livroRepository.salvar(cartasDoSul);
        livroRepository.salvar(meuLivro);
    }
}
