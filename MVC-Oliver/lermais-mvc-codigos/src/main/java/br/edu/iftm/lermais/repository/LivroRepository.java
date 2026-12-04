package br.edu.iftm.lermais.repository;

import br.edu.iftm.lermais.model.Autor;
import br.edu.iftm.lermais.model.Livro;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class LivroRepository {

    private final JdbcTemplate jdbc;

    public LivroRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void salvar(Livro livro) {
        String sql = "INSERT INTO livro (id_livro, titulo, genero, paginas, autor_id_autor) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(
            sql,
            livro.getId(),
            livro.getTitulo(),
            livro.getGenero(),
            livro.getPaginas(),
            livro.getAutor().getId()
        );
    }

    public Livro buscarPorId(int id) {
        String sql = """
            SELECT l.id_livro, l.titulo, l.genero, l.paginas,
                   a.id_autor, a.nome, a.nacionalidade
            FROM livro l
            JOIN autor a ON l.autor_id_autor = a.id_autor
            WHERE l.id_livro = ?
            """;

        return jdbc.queryForObject(sql, (rs, rowNum) -> {
            Autor autor = new Autor(
                rs.getInt("id_autor"),
                rs.getString("nome"),
                rs.getString("nacionalidade")
            );
            return new Livro(
                rs.getInt("id_livro"),
                rs.getString("titulo"),
                rs.getString("genero"),
                rs.getInt("paginas"),
                autor
            );
        }, id);
    }

    public int contarLivros() {
        String sql = "SELECT COUNT(*) FROM livro";
        Integer total = jdbc.queryForObject(sql, Integer.class);
        return total != null ? total : 0;
    }

    public double mediaPaginas() {
        String sql = "SELECT AVG(CAST(paginas AS DOUBLE)) FROM livro";
        Double media = jdbc.queryForObject(sql, Double.class);
        return media != null ? media : 0.0;
    }

    public int contarLivrosDoAutor(int idAutor) {
        String sql = "SELECT COUNT(*) FROM livro WHERE autor_id_autor = ?";
        Integer total = jdbc.queryForObject(sql, Integer.class, idAutor);
        return total != null ? total : 0;
    }
}
