import java.util.ArrayList;
import java.util.List;

public class Entrada {
    public int quantidadeProcessos;
    public int quantidadeRecursos;
    public List<Processo> processos;
    public List<Recurso> recursos;

    public Entrada(int quantidadeProcessos,int quantidadeRecursos) {
        this.quantidadeProcessos = quantidadeProcessos;
        this.quantidadeRecursos = quantidadeRecursos;
        processos = new ArrayList<>();
        recursos = new ArrayList<>();
        /*for (int i = 1; i <= quantidadeRecursos; i++) {
            recursos.add(new Recurso(i));
        }*/
    }

    public Processo adicionarProcesso(String linhaAlocados, String linhaRequisitados) {

        String[] alocados = linhaAlocados.trim().split("\\s+");

        String[] requisitados = linhaRequisitados.trim().split("\\s+");

        String nome_proc = alocados[0];

        Processo processo = new Processo(nome_proc);

        for (int i = 1; i < alocados.length; i++) {
            processo.alocar(alocados[i]);
        }

        for (int i = 1; i < requisitados.length; i++) {
            processo.requisitar(requisitados[i]);
        }

        processos.add(processo);
        return processo;
    }

}