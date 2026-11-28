import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class GerenciarArquivos {

    public static EntradaSistema lerArquivo(String nomeArquivo) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            int quantidadeProcessos = Integer.parseInt(reader.readLine().trim());
            int quantidadeRecursos = Integer.parseInt(reader.readLine().trim());

            EntradaSistema entrada = new EntradaSistema(quantidadeRecursos);

            StringTokenizer tokenizer =
                    new StringTokenizer(reader.readLine().trim());

            for (int i = 0; i < quantidadeRecursos; i++) {
                entrada.disponiveis[i] =
                        Integer.parseInt(tokenizer.nextToken());
                entrada.recursos.add(new Recurso(i, entrada.disponiveis[i]));
            }

            for (int i = 0; i < quantidadeProcessos; i++) {
                tokenizer = new StringTokenizer(reader.readLine().trim());
                Processo processo = new Processo(i, quantidadeRecursos);

                for (int j = 0; j < quantidadeRecursos; j++) {
                    processo.alocados[j] =
                            Integer.parseInt(tokenizer.nextToken());
                }

                for (int j = 0; j < quantidadeRecursos; j++) {
                    processo.necessidades[j] =
                            Integer.parseInt(tokenizer.nextToken());
                }

                entrada.processos.add(processo);
            }

            return entrada;
        }
    }

    public static void escreverArquivos(
            String nomeSaida,
            boolean estadoSeguro) throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeSaida))) {
            writer.println(estadoSeguro ? "SEGURO" : "INSEGURO");
        }
    }
}