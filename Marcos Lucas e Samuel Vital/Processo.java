import java.util.ArrayList;
import java.util.List;

public class Processo {
    private String id;

    private List<Recurso> recursosAlocados;
    private List<Recurso> recursosSolicitados;

    public Processo(String id) {
        this.id = id;
        this.recursosAlocados = new ArrayList<>();
        this.recursosSolicitados = new ArrayList<>();
    }
    public String getID() {
        return id;
    }
    public void adicionarRecursoAlocado(Recurso recurso) {
        recursosAlocados.add(recurso);
    }
    public void adicionarRecursoSolicitado(Recurso recurso) {
        recursosSolicitados.add(recurso);
    }
    @Override
    public String toString() {
        return id + "| Alocados: " + recursosAlocados + "| Solicitados: " + recursosSolicitados;
    }
}

//AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA
