package controller;

import repository.LivroRepositorio;
import model.Livro;

public class LivroController {

    private LivroRepositorio repo = LivroRepositorio.getInstancia();

    public void cadastrarLivro(String titulo, String autor, int ano) {
        Livro livro = new Livro(titulo, autor, ano);
        repo.adicionar(livro);
        System.out.println("Livro cadastrado!");
    }

    public void listarLivros() {
        for (Livro livro : repo.listar()) {
            System.out.println(livro.getTitulo() + " - " + livro.getAutor());
        }
    }
}
