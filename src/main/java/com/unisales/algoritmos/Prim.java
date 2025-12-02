package com.unisales.algoritmos;

import com.unisales.model.Aresta;
import com.unisales.model.Grafo;
import java.util.List;
import java.util.PriorityQueue;

public class Prim {

  public static long calcular(Grafo grafo, int verticeInicial) {
    int numVertices = grafo.getNumVertices();
    PriorityQueue<Aresta> filaPrioridade = new PriorityQueue<>();
    boolean[] visitados = new boolean[numVertices + 1];
    long custoTotal = 0;
    int arestasAdicionadas = 0;

    visitarVertice(grafo, filaPrioridade, visitados, verticeInicial);

    while (!filaPrioridade.isEmpty() && arestasAdicionadas < numVertices - 1) {
      Aresta arestaBarata = filaPrioridade.poll();
      int destino = arestaBarata.destino();

      if (visitados[destino]) continue;

      custoTotal += arestaBarata.peso();
      arestasAdicionadas++;
      visitarVertice(grafo, filaPrioridade, visitados, destino);
    }

    return custoTotal;
  }

  private static void visitarVertice(
    Grafo grafo,
    PriorityQueue<Aresta> fila,
    boolean[] visitados,
    int vertice
  ) {
    visitados[vertice] = true;
    List<Aresta> arestasSaindo = grafo.getListaAdjacencia().get(vertice);

    for (Aresta aresta : arestasSaindo) {
      if (!visitados[aresta.destino()]) {
        fila.add(aresta);
      }
    }
  }
}