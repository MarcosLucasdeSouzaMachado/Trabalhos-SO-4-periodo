public class Recurso {
    private final int numero;
    private final String nome;

    public Recurso(int numero) {
        this.numero = numero;
        this.nome = "R" + numero;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return nome;
    }
}