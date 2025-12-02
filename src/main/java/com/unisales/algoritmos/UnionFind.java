package com.unisales.algoritmos;

public class UnionFind {

  private final int[] pai;

  public UnionFind(int n) {
    this.pai = new int[n + 1];
    for (int i = 1; i <= n; i++) {
      this.pai[i] = i;
    }
  }

  public int find(int i) {
    if (this.pai[i] != i) this.pai[i] = find(this.pai[i]);
    return this.pai[i];
  }

  public void union(int i, int j) {
    int raizI = find(i);
    int raizJ = find(j);
    if (raizI != raizJ) this.pai[raizI] = raizJ;
  }
}