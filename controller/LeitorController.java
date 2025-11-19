package controller;

import repository.LeitorRepositorio;
import model.Leitor;

public class LeitorController {

    private LeitorRepositorio repo = LeitorRepositorio.getInstancia();

    public void cadastrarLeitor(String nome, String cpf, int matricula) {
        Leitor l = new Leitor(nome, cpf, matricula);
        repo.adicionar(l);
    }

    public void listarLeitores() {
        for (Leitor leitor : repo.listar()) {
            System.out.println(leitor.getNome() + " - Matricula: " + leitor.getMatricula());
        }
    }
}
