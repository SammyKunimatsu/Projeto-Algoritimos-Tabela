package com.unisales;

import com.unisales.algoritmos.Dijkstra;
import com.unisales.algoritmos.Kruskal;
import com.unisales.algoritmos.Prim;
import com.unisales.io.LeitorDeGrafos;
import com.unisales.model.Grafo;

import java.io.IOException;

public class Main {

  private static final String[] ARQUIVOS_DE_TESTE = {
    "dados/USA-road-d.NY.gr",
    "dados/USA-road-d.BAY.gr",
    "dados/USA-road-d.COL.gr"
  };

  public static void main(String[] args) {
    LeitorDeGrafos leitor = new LeitorDeGrafos();

    for (String nomeArquivo : ARQUIVOS_DE_TESTE) {
      try {
        System.out.println(">>> Processando Grafo: " + nomeArquivo + " <<<");

        Grafo grafo = leitor.lerArquivo(nomeArquivo);
        int n = grafo.getNumVertices();
        int m = grafo.getNumArestas();

        System.out.printf("   n (Vértices): %d%n", n);
        System.out.printf("   m (Arestas):  %d%n", m);

        long inicioDijkstra = System.nanoTime();
        long custoDijkstra = Dijkstra.calcularCustoDoUltimoVertice(grafo, 1);
        long fimDijkstra = System.nanoTime();
        double tempoDijkstra = (fimDijkstra - inicioDijkstra) / 1_000_000_000.0;
        System.out.printf("   CM (Dijkstra) - Custo: %-15d | Tempo: %.6fs%n", custoDijkstra, tempoDijkstra);

        long inicioKruskal = System.nanoTime();
        long custoKruskal = Kruskal.calcular(grafo);
        long fimKruskal = System.nanoTime();
        double tempoKruskal = (fimKruskal - inicioKruskal) / 1_000_000_000.0;
        System.out.printf("   AGM (Kruskal) - Custo: %-15d | Tempo: %.6fs%n", custoKruskal, tempoKruskal);

        long inicioPrim = System.nanoTime();
        long custoPrim = Prim.calcular(grafo, 1);
        long fimPrim = System.nanoTime();
        double tempoPrim = (fimPrim - inicioPrim) / 1_000_000_000.0;
        System.out.printf("   AGM (Prim)    - Custo: %-15d | Tempo: %.6fs%n", custoPrim, tempoPrim);

        System.out.println("--------------------------------------------------\n");

      } catch (IOException e) {
        System.err.println("!!! Falha ao processar o arquivo: " + nomeArquivo + " !!!");
        e.printStackTrace();
        System.out.println("--------------------------------------------------\n");
      }
    }
  }
}