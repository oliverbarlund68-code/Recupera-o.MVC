package br.edu.iftm.lermais.repository;

import br.edu.iftm.lermais.model.Autor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AutorRepository {

    private final JdbcTemplate jdbc;

    public AutorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void salvar(Autor autor) {
        String sql = "INSERT INTO autor (id_autor, nome, nacionalidade) VALUES (?, ?, ?)";
        jdbc.update(sql, autor.getId(), autor.getNome(), autor.getNacionalidade());
    }
}
