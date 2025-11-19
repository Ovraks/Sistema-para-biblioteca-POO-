package repository;

import model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoRepositorio {
    private static EmprestimoRepositorio instancia;
    private List<Emprestimo> emprestimos = new ArrayList<>();

    private EmprestimoRepositorio() {}

    public static EmprestimoRepositorio getInstancia() {
        if (instancia == null) instancia = new EmprestimoRepositorio();
        return instancia;
    }

    public void adicionar(Emprestimo emp) {
        emprestimos.add(emp);
    }

    public List<Emprestimo> listar() {
        return emprestimos;
    }
}
