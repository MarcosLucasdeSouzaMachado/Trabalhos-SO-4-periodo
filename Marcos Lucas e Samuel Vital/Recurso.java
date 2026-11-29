public class Recurso {
    private final int numero;
    private final String nome;

    public Recurso(int numero) {
        this.numero = numero;
        this.nome = "R" + numero;
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}