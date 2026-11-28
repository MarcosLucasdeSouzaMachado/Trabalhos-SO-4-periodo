import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            GerenciadorRecursos gerenciador = new GerenciadorRecursos();

            for (int i = 1; i <= 10; i++) {
                String nomeEntrada =
                        String.format("D://TESTE-%02d.txt", i);
                String nomeSaida =
                        String.format("D://TESTE-%02d-RESULTADO.txt", i);

                System.out.println("Processando " + nomeEntrada + "...");

                EntradaSistema entrada =
                        GerenciarArquivos.lerArquivo(nomeEntrada);

                boolean estadoSeguro =
                        gerenciador.estaEmEstadoSeguro(entrada);

                GerenciarArquivos.escreverArquivos(
                        nomeSaida,
                        estadoSeguro);

                System.out.println(nomeSaida + " feito");
            }

            System.out.println("Todos os arquivos criados");
        } catch (IOException e) {
            System.out.println("Erro lendo ou escrevendo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}