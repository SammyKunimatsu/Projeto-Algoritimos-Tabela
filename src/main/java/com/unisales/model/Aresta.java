package com.unisales.model;

public record Aresta(int origem, int destino, long peso) implements Comparable<Aresta> {

  @Override
  public int compareTo(Aresta outra) {
    return Long.compare(this.peso, outra.peso);
  }
}