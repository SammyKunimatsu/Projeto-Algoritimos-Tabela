package com.unisales.model;

import java.util.ArrayList;
import java.util.List;

public class Grafo {

  private final int numVertices;
  private final int numArestas;
  private final List<List<Aresta>> listaAdjacencia;

  public Grafo(int numVertices, int numArestas) {
    this.numVertices = numVertices;
    this.numArestas = numArestas;

    this.listaAdjacencia = new ArrayList<>(numVertices + 1);
    for (int i = 0; i <= numVertices; i++) {
      this.listaAdjacencia.add(new ArrayList<>());
    }
  }

  public void adicionarAresta(int origem, int destino, long peso) {
    if (origem > this.numVertices || destino > this.numVertices || origem < 1 || destino < 1) {
      System.err.println("Aviso: Vértice inválido (" + origem + "->" + destino + ") ignorado.");
      return;
    }

    Aresta aresta = new Aresta(origem, destino, peso);
    this.listaAdjacencia.get(origem).add(aresta);
  }

  public List<Aresta> getTodasArestas() {
    List<Aresta> todasArestas = new ArrayList<>(this.numArestas);
    for (int i = 1; i <= this.numVertices; i++) {
      todasArestas.addAll(this.listaAdjacencia.get(i));
    }
    return todasArestas;
  }

  public int getNumVertices() { return this.numVertices; }
  public int getNumArestas() { return this.numArestas; }
  public List<List<Aresta>> getListaAdjacencia() { return this.listaAdjacencia; }

}