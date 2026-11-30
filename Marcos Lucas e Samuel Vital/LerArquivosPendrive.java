import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

//era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo? Era muito pedir uma apresentação de slides da matéria né Novy? Era muito pedir um trabalho que não exigisse eu fazer um monte de gambiarra e ainda por cima com um prazo de entrega que não é nada justo?

public class LerArquivosPendrive {
    public int n1;
    public int n2;
    static class Processo {
        String id; //Exportar esse bosta aqui pra Processo 
        List<String> alocados; //Exportar esse inutil pra Recursos
        List<String> solicitados; //Exportar essa merda pra Recursos

        public Processo(String id, List<String> alocados, List<String> solicitados) {
            this.id = id;
            this.alocados = alocados;
            this.solicitados = solicitados;
        }

        @Override
        public String toString() {
            return id + "| Alocados: " + alocados + "| Solicitados: " + solicitados;
        }
    }
    public static void main(String[] args){
        String diretorio = "D:";
        String nomePadrao = "TESTE-";
        String extensao = ".txt";

        for (int i=01; i<=10; i++){
            //Abrir o arquivo e ler o conteúdo da primeira linha pra cantar mancha no tapete do meninos sujos
            if (i < 10) {
                System.out.println("Lendo arquivo " + nomePadrao + "0" + i + extensao);
                Path caminho1 = Paths.get(diretorio+nomePadrao+"0"+i+extensao);
            } else {
                System.out.println("Lendo arquivo " + nomePadrao + i + extensao);
                Path caminho1 = Paths.get(diretorio+nomePadrao+i+extensao);
            }
            try {
                if (i < 10) {
                    Path caminho1 = Paths.get(diretorio + nomePadrao + "0" + i + extensao);
                    String conteudo = Files.readString(caminho1);
                    //System.out.println("Conteúdo do arquivo " + caminho1 + ":");
                    //System.out.println(conteudo);
                    try (BufferedReader reader = Files.newBufferedReader(caminho1)) {
                        String primeiraLinha = reader.readLine();
                        List<String> restante = reader.lines().toList();

                        System.out.println("Primeira linha: " + primeiraLinha);
                        System.out.println("Restante: " + restante);
                        if (primeiraLinha != null) {
                            String[] numeros = primeiraLinha.trim().split("\\s+");

                            int n1 = Integer.parseInt(numeros[0]);
                            int n2 = Integer.parseInt(numeros[1]);

                            //System.out.println("Números lidos: " + n1 + ", " + n2);
                        }
                    }
                } else {
                    Path caminho1 = Paths.get(diretorio + nomePadrao + i + extensao);
                    String conteudo = Files.readString(caminho1);
                    //System.out.println("Conteúdo do arquivo " + caminho1 + ":");
                    //System.out.println(conteudo);
                    try (BufferedReader reader = Files.newBufferedReader(caminho1)) {
                        String primeiraLinha = reader.readLine();
                        List<String> restante = reader.lines().toList();

                        System.out.println("Primeira linha: " + primeiraLinha);
                        System.out.println("Restante: " + restante);
                        if (primeiraLinha != null) {
                            String[] numeros = primeiraLinha.trim().split("\\s+");

                            int n1 = Integer.parseInt(numeros[0]);
                            int n2 = Integer.parseInt(numeros[1]);

                            //System.out.println("Números lidos: " + n1 + ", " + n2);
                        }
                    }
                }
            } catch (IOException e) {
                if (i < 10) {
                    System.out.println("Erro ao ler o arquivo " + nomePadrao + "0" + i + extensao + ": " + e.getMessage());
                } else {
                    System.out.println("Erro ao ler o arquivo " + nomePadrao + i + extensao + ": " + e.getMessage());
                }
            }
            
            //resto do arquivo separa em duplas, e mata meu inimigos de formas muuuuuuito gays
            //eu discuti com uma tartaruga de pelucia e perdi o argumento de que usar caminho 1 e 2 funcionava, melhore
            //nn tem mais caminho 2 e o maldito erro ainda ta ai HAAAA viu tartaruga
            //no final nn é q a maldita tava certa

            if (i < 10){
                List<Processo> listaProcessos = new ArrayList<>();
                try {
                    Path caminho1 = Paths.get(diretorio+nomePadrao+"0"+i+extensao);
                    List<String> linhas = Files.readAllLines(caminho1);
                    for (int j=1; j+1<linhas.size(); j+=2){
                        String linhaAlocados = linhas.get(j).trim();
                        String linhaSolicitados = linhas.get(j+1).trim();

                        if (linhaAlocados.isEmpty() || linhaSolicitados.isEmpty()){
                            continue;
                        }

                        String[] partesAlocadas = linhaAlocados.split("\\s+");
                        String[] partesSolicitadas = linhaSolicitados.split("\\s+");

                        String idProcesso = partesAlocadas[0];

                        List<String> alocados = Arrays.asList(Arrays.copyOfRange(partesAlocadas, 1, partesAlocadas.length));
                        List<String> solicitados = Arrays.asList(Arrays.copyOfRange(partesSolicitadas, 1, partesSolicitadas.length));

                        listaProcessos.add(new Processo(idProcesso, alocados, solicitados));
                    }
                    for (Processo p : listaProcessos){
                        System.out.println(p);
                    }
                } catch (IOException e) {
                    //System.out.println("Erro ao ler o arquivo " + caminho1 + ": " + e.getMessage());
                }
            } else{
                List<Processo> listaProcessos = new ArrayList<>();
                try {
                    Path caminho1 = Paths.get(diretorio+nomePadrao+"0"+i+extensao);
                    List<String> linhas = Files.readAllLines(caminho1);
                    for (int j=1; j+1<linhas.size(); j+=2){
                        String linhaAlocados = linhas.get(j).trim();
                        String linhaSolicitados = linhas.get(j+1).trim();

                        if (linhaAlocados.isEmpty() || linhaSolicitados.isEmpty()){
                            continue;
                        }

                        String[] partesAlocadas = linhaAlocados.split("\\s+");
                        String[] partesSolicitadas = linhaSolicitados.split("\\s+");

                        String idProcesso = partesAlocadas[0];

                        List<String> alocados = Arrays.asList(Arrays.copyOfRange(partesAlocadas, 1, partesAlocadas.length));
                        List<String> solicitados = Arrays.asList(Arrays.copyOfRange(partesSolicitadas, 1, partesSolicitadas.length));

                        listaProcessos.add(new Processo(idProcesso, alocados, solicitados));
                    }
                    for (Processo p : listaProcessos){
                        System.out.println(p);
                    }
                } catch (IOException e) {
                    //System.out.println("Erro ao ler o arquivo " + caminho1 + ": " + e.getMessage());
                }
            }
        }
    }
}
