import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            // Pasta que deve conter os arquivos TESTE-XX.txt
            String diretorio =
                    args.length > 0
                            ? args[0]
                            : "D:/";

            File pasta = new File(diretorio);

            if (!pasta.exists() || !pasta.isDirectory()) {
                System.out.println("Diretório inválido: " + diretorio);
                return;
            }

            for (int i = 1; i <= 10; i++) {
                String numero = String.format("%02d", i);
                String nomeEntrada =
                        "TESTE-" + numero + ".txt";

                File arquivoEntrada =
                        new File(pasta, nomeEntrada);

                if (!arquivoEntrada.exists()) {
                    System.out.println(
                            "Arquivo não encontrado: "
                                    + arquivoEntrada.getAbsolutePath());
                    continue;
                }

                String nomeSaida =
                        "TESTE-" + numero + "-RESULTADO.txt";

                File arquivoSaida =
                        new File(pasta, nomeSaida);

                Entrada entrada =
                        GerenciadorArquivos.lerArquivo(
                                arquivoEntrada);

                ListasComponentes componentes =
                        DetectorImpasse.detectar(entrada);

                GerenciadorArquivos.escreverArquivo(
                        arquivoSaida,
                        componentes);

                System.out.println(
                        "Processado: " + arquivoEntrada.getName());
            }
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}