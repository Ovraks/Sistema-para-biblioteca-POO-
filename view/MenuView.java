package view;

import controller.*;
import java.util.Scanner;

public class MenuView {

    private LivroController livroCtrl = new LivroController();
    private LeitorController leitorCtrl = new LeitorController();
    private EmprestimoController empCtrl = new EmprestimoController();

    private Scanner sc = new Scanner(System.in);

    public void exibirMenu() {
        int opc;

        do {
            System.out.println("===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Cadastrar Leitor");
            System.out.println("4. Listar Leitores");
            System.out.println("5. Emprestar Livro");
            System.out.println("6. Devolver Livro");
            System.out.println("0. Sair");
            System.out.print("Selecione: ");
            opc = sc.nextInt(); sc.nextLine();

            switch (opc) {
                case 1 -> cadastrarLivro();
                case 2 -> livroCtrl.listarLivros();
                case 3 -> cadastrarLeitor();
                case 4 -> leitorCtrl.listarLeitores();
                case 5 -> emprestarLivro();
                case 6 -> devolverLivro();
            }

        } while (opc != 0);
    }

    private void cadastrarLivro() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Ano: ");
        int ano = sc.nextInt(); sc.nextLine();

        livroCtrl.cadastrarLivro(titulo, autor, ano);
    }

    private void cadastrarLeitor() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Matrícula: ");
        int mat = sc.nextInt(); sc.nextLine();

        leitorCtrl.cadastrarLeitor(nome, cpf, mat);
    }

    private void emprestarLivro() {
        System.out.print("Título do livro: ");
        String titulo = sc.nextLine();
        System.out.print("Matrícula do leitor: ");
        int mat = sc.nextInt(); sc.nextLine();

        empCtrl.emprestar(titulo, mat);
    }

    private void devolverLivro() {
        System.out.print("Título do livro: ");
        String titulo = sc.nextLine();
        empCtrl.devolver(titulo);
    }
}
