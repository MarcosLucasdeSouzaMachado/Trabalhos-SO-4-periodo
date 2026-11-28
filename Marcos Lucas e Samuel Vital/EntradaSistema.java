import java.util.ArrayList;
import java.util.List;

public class EntradaSistema {
    public int[] disponiveis;
    public List<Recurso> recursos;
    public List<Processo> processos;

    public EntradaSistema(int quantidadeRecursos) {
        this.disponiveis = new int[quantidadeRecursos];
        this.recursos = new ArrayList<>();
        this.processos = new ArrayList<>();
    }
}