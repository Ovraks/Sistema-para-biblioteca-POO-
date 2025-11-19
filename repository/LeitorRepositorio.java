package repository;

import model.Leitor;
import java.util.ArrayList;
import java.util.List;

public class LeitorRepositorio {
    private static LeitorRepositorio instancia;
    private List<Leitor> leitores = new ArrayList<>();

    private LeitorRepositorio() {}

    public static LeitorRepositorio getInstancia() {
        if (instancia == null) instancia = new LeitorRepositorio();
        return instancia;
    }

    public void adicionar(Leitor leitor) {
        leitores.add(leitor);
    }

    public List<Leitor> listar() {
        return leitores;
    }

    public Leitor buscarPorMatricula(int matricula) {
        for (Leitor l : leitores) {
            if (l.getMatricula() == matricula) return l;
        }
        return null;
    }
}
