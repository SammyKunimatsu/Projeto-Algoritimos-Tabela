package com.unisales.algoritmos;

import com.unisales.model.Aresta;
import com.unisales.model.Grafo;
import java.util.Collections;
import java.util.List;

public class Kruskal {

  public static long calcular(Grafo grafo) {
    List<Aresta> todasArestas = grafo.getTodasArestas();
    Collections.sort(todasArestas);

    int numVertices = grafo.getNumVertices();
    UnionFind uf = new UnionFind(numVertices);

    long custoTotal = 0;
    int arestasAdicionadas = 0;

    for (Aresta aresta : todasArestas) {
      int origem = aresta.origem();
      int destino = aresta.destino();

      if (uf.find(origem) != uf.find(destino)) {
        custoTotal += aresta.peso();
        arestasAdicionadas++;
        uf.union(origem, destino);

        if (arestasAdicionadas == numVertices - 1) break;
      }
    }

    return custoTotal;
  }
}