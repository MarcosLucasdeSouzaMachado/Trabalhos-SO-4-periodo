import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static final String DIRETORIO = "D:/";
    private static final String PREFIXO = "TESTE-";
    private static final String EXTENSAO = ".txt";

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            String numero =
                    (i < 10 ? "0" : "") + i;

            Path entrada =
                    Paths.get(DIRETORIO + PREFIXO + numero + EXTENSAO);

            Path saida =
                    Paths.get(DIRETORIO + PREFIXO + numero + "-RESULTADO.txt");

            processarArquivo(entrada, saida);
        }
    }

    private static void processarArquivo(
            Path entrada,
            Path saida) {

        Map<String, Processo> processos = new HashMap<>();
        Map<String, Recurso> recursos = new HashMap<>();

        try (BufferedReader leitor =
                     Files.newBufferedReader(
                             entrada,
                             StandardCharsets.UTF_8);

             BufferedWriter escritor =
                     Files.newBufferedWriter(
                             saida,
                             StandardCharsets.UTF_8)) {

            String primeiraLinha = leitor.readLine();

            if (primeiraLinha == null) {
                throw new IOException("O arquivo está vazio.");
            }

            String[] dadosQuantidade =
                    primeiraLinha.trim().split("\\s+");

            int quantidadeProcessos =
                    Integer.parseInt(dadosQuantidade[0]);

            for (int i = 0; i < quantidadeProcessos; i++) {
                String linhaAlocacao = leitor.readLine();
                String linhaSolicitacao = leitor.readLine();

                if (linhaAlocacao == null
                        || linhaSolicitacao == null) {

                    throw new IOException(
                            "Arquivo incompleto: "
                                    + entrada);
                }

                ProcessamentoResultado resultado =
                        processarProcesso(
                                linhaAlocacao,
                                linhaSolicitacao,
                                processos,
                                recursos);

                escritor.write(resultado.processo().toString());
                escritor.newLine();

                resultado.registrarRecursosSolicitados();
            }

            System.out.println(
                    "Arquivo criado: " + saida);

        } catch (IOException | NumberFormatException erro) {
            System.out.println(
                    "Erro ao processar "
                            + entrada
                            + ": "
                            + erro.getMessage());
        }
    }

    private static ProcessamentoResultado processarProcesso(
            String linhaAlocacao,
            String linhaSolicitacao,
            Map<String, Processo> processos,
            Map<String, Recurso> recursos) {

        String[] alocados =
                linhaAlocacao.trim().split("\\s+");

        String[] solicitados =
                linhaSolicitacao.trim().split("\\s+");

        String idProcesso = alocados[0];

        Processo processo =
                processos.computeIfAbsent(
                        idProcesso,
                        Processo::new);

        for (int i = 1; i < alocados.length; i++) {
            Recurso recurso =
                    recursos.computeIfAbsent(
                            alocados[i],
                            Recurso::new);

            processo.adicionarRecursoAlocado(recurso);
        }

        for (int i = 1; i < solicitados.length; i++) {
            Recurso recurso =
                    recursos.computeIfAbsent(
                            solicitados[i],
                            Recurso::new);

            processo.adicionarRecursoSolicitado(recurso);
        }

        return new ProcessamentoResultado(processo);
    }

    private record ProcessamentoResultado(Processo processo) {
        void registrarRecursosSolicitados() {
        }
    }
}