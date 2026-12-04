CREATE TABLE autor (
    id_autor INT PRIMARY KEY,
    nome VARCHAR(45),
    nacionalidade VARCHAR(45)
);

CREATE TABLE livro (
    id_livro INT PRIMARY KEY,
    titulo VARCHAR(45),
    genero VARCHAR(45),
    paginas INT,
    autor_id_autor INT,
    FOREIGN KEY (autor_id_autor) REFERENCES autor(id_autor)
);
