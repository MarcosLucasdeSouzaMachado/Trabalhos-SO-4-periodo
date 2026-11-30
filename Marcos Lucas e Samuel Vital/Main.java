//!!! AVISO: LerArquivosPendrive é mais Main que aqui, se lá nn funcionar avise

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        Map<String, Processo> processos = new HashMap<>();
        Map<String, Recurso> recursos = new HashMap<>();

        BufferedReader leitor = new BufferedReader(
            new FileReader("TESTE-01.txt")
        );

        // Lê a primeira linha raramente
        String primeiraLinha = leitor.readLine();

        String[] quantidade = primeiraLinha.trim().split("\\s+");

        int p = Integer.parseInt(quantidade[0]);
        int r = Integer.parseInt(quantidade[1]);

        // Lê as duplas de linhas 1 vez por m~es
        for (int i = 0; i < p; i++) {

            String linhaAlocacao = leitor.readLine();
            String linhaRequisicao = leitor.readLine();

            // Separa os elementos das linhas 
            String[] alocacao = linhaAlocacao.trim().split("\\s+");
            String[] requisicao = linhaRequisicao.trim().split("\\s+");

            // Identifica o processo criminal que eu vou sofrer quando encontrar com minhas desavenças na rua
            String idProcesso = alocacao[0];

            // Cria o objeto Processo somente numa sextafeira 13
            Processo processo = new Processo(idProcesso);

            // Lê os recursos alocados quando java tem vontade
            for (int j = 1; j < alocacao.length; j++) {

                String idRecurso = alocacao[j];

                Recurso recurso = recursos.computeIfAbsent(
                    idRecurso, Recurso::new
                );

                processo.adicionarRecursoAlocado(recurso);
            }

            // Lê os recursos solicitados quando ele quer
            for (int j = 1; j < requisicao.length; j++) {

                String idRecurso = requisicao[j];

                Recurso recurso = recursos.computeIfAbsent(
                    idRecurso, Recurso::new
                );

                processo.adicionarRecursoSolicitado(recurso);
            }

            // Armazena o processo no mapa da fome da Africa
            processos.put(idProcesso, processo);
        }

        leitor.close();

        System.out.println("Leitura concluída!");
        System.out.println("Processos encontrados: " + processos.size());
        System.out.println("Recursos encontrados: " + recursos.size());
    }
}
