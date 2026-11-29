import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            String diretorio =
                    args.length > 0 ? args[0] : ".";

            File pasta = new File(diretorio);

            if (!pasta.exists() || !pasta.isDirectory()) {
                System.out.println(
                        "Diretório inválido: " + diretorio);
                return;
            }

            for (int i = 1; i <= 10; i++) {
                String numero = String.format("%02d", i);

                File arquivoEntrada = new File(
                        pasta,
                        "TESTE-" + numero + ".txt");

                if (!arquivoEntrada.exists()) {
                    continue;
                }

                Entrada entrada =
                        GerenciadorArquivos.lerArquivo(
                                arquivoEntrada);

                String nomeResultado =
                        "TESTE-" + numero
                                + "-RESULTADO.txt";

                File arquivoResultado =
                        new File(pasta, nomeResultado);

                GerenciadorArquivos.criarArquivoResultado(
                        arquivoResultado);
            }
        } catch (IOException erro) {
            System.out.println(
                    "Erro: " + erro.getMessage());
        }
    }
}