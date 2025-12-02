package com.unisales.algoritmos;

import com.unisales.model.Aresta;
import com.unisales.model.Grafo;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {

  private static record Par(int vertice, long distancia) implements Comparable<Par> {
    @Override
    public int compareTo(Par outro) {
      return Long.compare(this.distancia, outro.distancia);
    }
  }

  public static long calcularCustoDoUltimoVertice(Grafo grafo, int verticeOrigem) {
    int numVertices = grafo.getNumVertices();
    long[] distancias = new long[numVertices + 1];
    Arrays.fill(distancias, Long.MAX_VALUE);

    PriorityQueue<Par> filaPrioridade = new PriorityQueue<>();

    distancias[verticeOrigem] = 0;
    filaPrioridade.add(new Par(verticeOrigem, 0));

    while (!filaPrioridade.isEmpty()) {
      Par parAtual = filaPrioridade.poll();
      int u = parAtual.vertice();
      long distanciaAtual = parAtual.distancia();

      if (distanciaAtual > distancias[u]) continue;

      List<Aresta> vizinhos = grafo.getListaAdjacencia().get(u);
      for (Aresta aresta : vizinhos) {
        int v = aresta.destino();
        long pesoAresta = aresta.peso();
        long novoCusto = distancias[u] + pesoAresta;

        if (novoCusto < distancias[v]) {
          distancias[v] = novoCusto;
          filaPrioridade.add(new Par(v, novoCusto));
        }
      }
    }
    
    return distancias[numVertices];
  }
}