import java.util.LinkedHashSet;
import java.util.Set;

public class Processo {
    private final int numero;
    private final String nome;

    private final Set<String> recursosAlocados =
            new LinkedHashSet<>();

    private final Set<String> recursosRequisitados =
            new LinkedHashSet<>();

    public Processo(int numero) {
        this.numero = numero;
        this.nome = "P" + numero;
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public void alocar(String recurso) {
        recursosAlocados.add(recurso);
    }

    public void requisitar(String recurso) {
        recursosRequisitados.add(recurso);
    }

    public Set<String> getRecursosAlocados() {
        return recursosAlocados;
    }

    public Set<String> getRecursosRequisitados() {
        return recursosRequisitados;
    }
}