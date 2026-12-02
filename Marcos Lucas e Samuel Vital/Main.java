import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) throws IOException {
        Map<String, Processo> processos = new HashMap<>();
        Map<String, Recurso> recursos = new HashMap<>();

        try (BufferedReader leitor =
                     new BufferedReader(new FileReader("TESTE-01.txt"));
             BufferedWriter escritor =
                     new BufferedWriter(new FileWriter("TESTE-01-RESULTADO.txt"))) {

            String primeiraLinha = leitor.readLine();
            if (primeiraLinha == null) {
                throw new IOException("O arquivo está vazio");
            }

            String[] quantidade = primeiraLinha.trim().split("\\s+");
            int p = Integer.parseInt(quantidade[0]);

            for (int i = 0; i < p; i++) {
                String linhaAlocacao = leitor.readLine();
                String linhaRequisicao = leitor.readLine();

                if (linhaAlocacao == null || linhaRequisicao == null) {
                    throw new IOException("Arquivo incompleto");
                }

                String[] alocacao = linhaAlocacao.trim().split("\\s+");
                String[] requisicao = linhaRequisicao.trim().split("\\s+");

                String idProcesso = alocacao[0];
                Processo processo = new Processo(idProcesso);

                for (int j = 1; j < alocacao.length; j++) {
                    Recurso recurso = recursos.computeIfAbsent(
                            alocacao[j], Recurso::new);
                    processo.adicionarRecursoAlocado(recurso);
                }

                for (int j = 1; j < requisicao.length; j++) {
                    Recurso recurso = recursos.computeIfAbsent(
                            requisicao[j], Recurso::new);
                    processo.adicionarRecursoSolicitado(recurso);
                }

                processos.put(idProcesso, processo);
                escritor.write(processo.toString());
                escritor.newLine();
            }
        }

        System.out.println("Arquivo TESTE-01-RESULTADO.txt criado.");
    }
}