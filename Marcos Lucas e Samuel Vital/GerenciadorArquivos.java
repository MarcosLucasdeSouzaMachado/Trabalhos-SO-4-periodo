import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorArquivos {

    public static Entrada lerArquivo(File arquivo) throws IOException {
        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(arquivo))) {

            String primeiraLinha = reader.readLine();

            if (primeiraLinha == null) {
                throw new IOException(
                        "Arquivo vazio: " + arquivo.getName());
            }

            String[] cabecalho =
                    primeiraLinha.trim().split("\\s+");

            if (cabecalho.length != 2) {
                throw new IOException(
                        "Cabeçalho inválido em "
                                + arquivo.getName());
            }

            int quantidadeProcessos =
                    Integer.parseInt(cabecalho[0]);

            int quantidadeRecursos =
                    Integer.parseInt(cabecalho[1]);

            if (quantidadeProcessos < 1
                    || quantidadeProcessos > 1024
                    || quantidadeRecursos < 1
                    || quantidadeRecursos > 1024) {
                throw new IOException(
                        "Quantidade de processos ou recursos inválida.");
            }

            Entrada entrada =
                    new Entrada(
                            quantidadeProcessos,
                            quantidadeRecursos);

            for (int i = 0; i < quantidadeProcessos; i++) {
                String linhaAlocados = reader.readLine();
                String linhaRequisitados = reader.readLine();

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

    public static void escreverArquivo(
            File arquivo,
            ListasComponentes componentes) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(arquivo))) {

            for (String componente : componentes.formatados) {
                writer.write(componente);
                writer.newLine();
            }
        }
    }
}