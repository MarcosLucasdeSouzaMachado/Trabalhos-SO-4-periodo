public class Processo {
    public int id;
    public int[] alocados;
    public int[] solicitados;

    public Processo(int id, int quantidadeRecursos) {
        this.id = id;
        this.alocados = new int[quantidadeRecursos];
        this.solicitados = new int[quantidadeRecursos];
    }
}