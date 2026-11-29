import java.util.ArrayList;
import java.util.List;

public class Entrada {
    private final int quantidadeProcessos;
    private final int quantidadeRecursos;
    private final List<Processo> processos =
            new ArrayList<>();

    private final List<Recurso> recursos =
            new ArrayList<>();

    public Entrada(
            int quantidadeProcessos,
            int quantidadeRecursos) {

        this.quantidadeProcessos = quantidadeProcessos;
        this.quantidadeRecursos = quantidadeRecursos;

        for (int i = 1; i <= quantidadeRecursos; i++) {
            recursos.add(new Recurso(i));
        }
    }

    public Processo adicionarProcesso(
            String linhaAlocados,
            String linhaRequisitados) {

        String[] alocados =
                linhaAlocados.trim().split("\\s+");

        String[] requisitados =
                linhaRequisitados.trim().split("\\s+");

        int numero =
                Integer.parseInt(alocados[0].substring(1));

        Processo processo = new Processo(numero);

        for (int i = 1; i < alocados.length; i++) {
            processo.alocar(alocados[i]);
        }

        for (int i = 1; i < requisitados.length; i++) {
            processo.requisitar(requisitados[i]);
        }

        processos.add(processo);
        return processo;
    }

    public int getQuantidadeProcessos() {
        return quantidadeProcessos;
    }

    public int getQuantidadeRecursos() {
        return quantidadeRecursos;
    }

    public List<Processo> getProcessos() {
        return processos;
    }

    public List<Recurso> getRecursos() {
        return recursos;
    }
}