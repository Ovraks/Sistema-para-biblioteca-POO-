package controller;

import model.*;
import repository.*;

public class EmprestimoController {

    private LivroRepositorio livroRepo = LivroRepositorio.getInstancia();
    private LeitorRepositorio leitorRepo = LeitorRepositorio.getInstancia();
    private EmprestimoRepositorio empRepo = EmprestimoRepositorio.getInstancia();

    public void emprestar(String titulo, int matricula) {
        Livro livro = livroRepo.buscarPorTitulo(titulo);
        Leitor leitor = leitorRepo.buscarPorMatricula(matricula);

        if (livro == null || !livro.isDisponivel()) {
            System.out.println("Livro indisponível ou não encontrado.");
            return;
        }

        if (leitor == null) {
            System.out.println("Leitor não encontrado.");
            return;
        }

        Emprestimo emp = new Emprestimo(livro, leitor);
        empRepo.adicionar(emp);
        livro.setDisponivel(false);

        System.out.println("Empréstimo realizado!");
    }

    public void devolver(String titulo) {
        Livro livro = livroRepo.buscarPorTitulo(titulo);
        if (livro == null || livro.isDisponivel()) {
            System.out.println("Livro não está emprestado.");
            return;
        }

        for (Emprestimo emp : empRepo.listar()) {
            if (emp.getLivro().equals(livro) && emp.getDataDevolucao() == null) {
                emp.registrarDevolucao();
                livro.setDisponivel(true);
                System.out.println("Devolução feita!");
                return;
            }
        }

        System.out.println("Empréstimo não encontrado.");
    }
}

