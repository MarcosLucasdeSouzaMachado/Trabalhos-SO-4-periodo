public class Processo {
    public int id;
    public int[] alocados;
    public int[] solicitados;

    public Processo(int id, int quantidadeRecursos) {
    this.id = id;
    this.alocados = new int[quantidadeRecursos];
    this.necessidades = new int[quantidadeRecursos];
}

public boolean terminou() {
    for (int necessidade : necessidades) {
        if (necessidade > 0) {
            return false;
        }
    }
    return true;
}
}   