import java.util.ArrayList;
import java.util.List;

public class EntradaSistema {
    public List<Processo> processos;
    public List<Recurso> recursos;

    public EntradaSistema() {
        this.processos = new ArrayList<>();
        this.recursos = new ArrayList<>();
    }
}