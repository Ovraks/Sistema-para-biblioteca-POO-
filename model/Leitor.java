package model;

public class Leitor extends Pessoa {
    private int matricula;

    public Leitor(String nome, String cpf, int matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
