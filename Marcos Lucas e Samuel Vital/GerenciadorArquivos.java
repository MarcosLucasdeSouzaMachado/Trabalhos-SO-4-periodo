import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GerenciadorArquivos {

    public static Entrada lerArquivo(File arquivo)
            throws IOException {

        try (BufferedReader leitor =
                     new BufferedReader(
                             new FileReader(arquivo))) {

            String linhaCabecalho = leitor.readLine();

            if (linhaCabecalho == null) {
                throw new IOException(
                        "Arquivo vazio: " + arquivo.getName());
            }

            String[] cabecalho =
                    linhaCabecalho.trim().split("\\s+");

            if (cabecalho.length != 2) {
                throw new IOException(
                        "Cabeçalho inválido em "
                                + arquivo.getName());
            }

            int quantidadeProcessos =
                    Integer.parseInt(cabecalho[0]);

            int quantidadeRecursos =
                    Integer.parseInt(cabecalho[1]);

            Entrada entrada =
                    new Entrada(
                            quantidadeProcessos,
                            quantidadeRecursos);

            for (int i = 0;
                 i < quantidadeProcessos;
                 i++) {

                String linhaAlocados = leitor.readLine();
                String linhaRequisitados = leitor.readLine();

                if (linhaAlocados == null
                        || linhaRequisitados == null) {

                    throw new IOException(
                            "Entrada incompleta em "
                                    + arquivo.getName());
                }

                entrada.adicionarProcesso(
                        linhaAlocados,
                        linhaRequisitados);
            }

            return entrada;
        }
    }

    public static void criarArquivoResultado(
            File arquivo) throws IOException {

        try (BufferedWriter escritor =
                     new BufferedWriter(
                             new FileWriter(arquivo))) {
            // Arquivo criado em branco.
        }
    }
}