//Versão de testes do Copilot, pq eu prescisava testar.

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DetectorImpasse {

    public static ListasComponentes detectar(Entrada entrada) {
        Map<String, List<String>> grafo =
                construirGrafo(entrada);

        Map<String, List<String>> transposto =
                criarGrafoTransposto(grafo);

        Set<String> visitados =
                new LinkedHashSet<>();

        List<String> ordem =
                new ArrayList<>();

        for (String no : grafo.keySet()) {
            primeiroPasso(
                    no,
                    grafo,
                    visitados,
                    ordem);
        }

        visitados.clear();

        Collections.reverse(ordem);

        ListasComponentes resultado =
                new ListasComponentes();

        for (String no : ordem) {
            if (!visitados.contains(no)) {
                Set<String> componente =
                        new LinkedHashSet<>();

                segundoPasso(
                        no,
                        transposto,
                        visitados,
                        componente);

                if (componentePossuiCiclo(
                        componente,
                        grafo)) {

                    List<String> processos =
                            new ArrayList<>();

                    List<String> recursos =
                            new ArrayList<>();

                    for (String elemento :
                            componente) {

                        if (elemento.startsWith("P")) {
                            processos.add(elemento);
                        } else if (elemento.startsWith("R")) {
                            recursos.add(elemento);
                        }
                    }

                    if (!processos.isEmpty()) {
                        resultado.adicionar(
                                processos,
                                recursos);
                    }
                }
            }
        }

        return resultado;
    }

    private static Map<String, List<String>> construirGrafo(Entrada entrada) {
    Map<String, List<String>> grafo = new LinkedHashMap<>();

    for (Processo processo : entrada.getProcessos()) {
        String nomeProcesso = processo.getNome();
        grafo.putIfAbsent(nomeProcesso, new ArrayList<>());

        // Requisição: processo -> recurso
        for (String recurso : processo.getRecursosRequisitados()) {
            grafo.get(nomeProcesso).add(recurso);
            grafo.putIfAbsent(recurso, new ArrayList<>());
        }

        // Alocação: recurso -> processo
        for (String recurso : processo.getRecursosAlocados()) {
            grafo.putIfAbsent(recurso, new ArrayList<>());
            grafo.get(recurso).add(nomeProcesso);
        }
    }

    return grafo;
}

    private static Map<String, List<String>>
            criarGrafoTransposto(
                    Map<String, List<String>> grafo) {

        Map<String, List<String>> transposto =
                new LinkedHashMap<>();

        for (String no : grafo.keySet()) {
            transposto.put(
                    no,
                    new ArrayList<>());
        }

        for (String origem : grafo.keySet()) {
            for (String destino :
                    grafo.get(origem)) {

                transposto
                        .get(destino)
                        .add(origem);
            }
        }

        return transposto;
    }

    private static void primeiroPasso(
            String no,
            Map<String, List<String>> grafo,
            Set<String> visitados,
            List<String> ordem) {

        if (visitados.contains(no)) {
            return;
        }

        visitados.add(no);

        for (String vizinho :
                grafo.getOrDefault(
                        no,
                        new ArrayList<>())) {

            primeiroPasso(
                    vizinho,
                    grafo,
                    visitados,
                    ordem);
        }

        ordem.add(no);
    }

    private static void segundoPasso(
            String no,
            Map<String, List<String>> transposto,
            Set<String> visitados,
            Set<String> componente) {

        visitados.add(no);
        componente.add(no);

        for (String vizinho :
                transposto.getOrDefault(
                        no,
                        new ArrayList<>())) {

            if (!visitados.contains(vizinho)) {
                segundoPasso(
                        vizinho,
                        transposto,
                        visitados,
                        componente);
            }
        }
    }

    private static boolean componentePossuiCiclo(
            Set<String> componente,
            Map<String, List<String>> grafo) {

        if (componente.size() == 1) {
            String no =
                    componente.iterator().next();

            for (String vizinho :
                    grafo.getOrDefault(
                            no,
                            new ArrayList<>())) {
                if (no.equals(vizinho)) {
                    return true;
                }
            }

            return false;
        }

        return true;
    }
}