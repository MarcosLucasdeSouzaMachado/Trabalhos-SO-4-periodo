import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ListasComponentes {
    public List<String> formatados;

    public ListasComponentes() {
        this.formatados = new ArrayList<>();
    }

    public void adicionar(
            List<String> processos,
            List<String> recursos) {

        processos = new ArrayList<>(processos);
        recursos = new ArrayList<>(recursos);

        Collections.sort(
                processos,
                Comparator.comparingInt(
                        ListasComponentes::numeroProcesso));

        Collections.sort(
                recursos,
                Comparator.comparingInt(
                        ListasComponentes::numeroRecurso));

        StringBuilder saida = new StringBuilder();

        for (String processo : processos) {
            if (saida.length() > 0) {
                saida.append(" ");
            }
            saida.append(processo);
        }

        for (String recurso : recursos) {
            if (saida.length() > 0) {
                saida.append(" ");
            }
            saida.append(recurso);
        }

        formatados.add(saida.toString());
    }

    private static int numeroProcesso(String nome) {
        return Integer.parseInt(nome.substring(1));
    }

    private static int numeroRecurso(String nome) {
        return Integer.parseInt(nome.substring(1));
    }
}