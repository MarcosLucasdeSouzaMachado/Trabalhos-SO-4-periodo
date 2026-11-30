import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            
            for (int i = 1; i <= 10; i++) {
                String numero = String.format("%02d", i);

                //File arquivoEntrada = new File("D://TESTE-" + numero + ".txt");
                File arquivoEntrada = new File("TESTE-" + numero + ".txt");

                if (!arquivoEntrada.exists()) {
                    continue;
                }

                Entrada entrada = GerenciadorArquivos.lerArquivo(arquivoEntrada);

                String nomeResultado = "D://TESTE-" + numero + "-RESULTADO.txt";

                File arquivoResultado = new File(nomeResultado);

                GerenciadorArquivos.criarArquivoResultado(arquivoResultado);

            }
        } catch (IOException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }
    }
}