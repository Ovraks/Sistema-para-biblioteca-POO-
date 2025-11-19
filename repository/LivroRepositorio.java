package repository;

import model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroRepositorio {
    private static LivroRepositorio instancia;
    private List<Livro> livros = new ArrayList<>();

    private LivroRepositorio() {}

    public static LivroRepositorio getInstancia() {
        if (instancia == null) instancia = new LivroRepositorio();
        return instancia;
    }

    public void adicionar(Livro livro) {
        livros.add(livro);
    }

    public List<Livro> listar() {
        return livros;
    }

    public Livro buscarPorTitulo(String titulo) {
        for (Livro l : livros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) return l;
        }
        return null;
    }
}
