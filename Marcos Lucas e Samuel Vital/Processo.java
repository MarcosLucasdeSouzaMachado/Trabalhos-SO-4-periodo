import java.util.LinkedHashSet;
import java.util.Set;

public class Processo {
    public String nome;
    public Set<String> recursosAlocados = new LinkedHashSet<>();
    public Set<String> recursosRequisitados = new LinkedHashSet<>();

    public Processo(String nome) {
        this.nome = nome;
    }

    public void alocar(String recurso) {
        recursosAlocados.add(recurso);
    }

    public void requisitar(String recurso) {
        recursosRequisitados.add(recurso);
    }
}