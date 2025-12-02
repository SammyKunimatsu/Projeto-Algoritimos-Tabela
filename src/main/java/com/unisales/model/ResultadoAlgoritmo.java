package com.unisales.model;

/**
 * Um 'record' simples para armazenar o resultado da execução de um algoritmo.
 *
 * Armazena o custo total (seja da AGM ou do caminho mínimo) e o tempo
 * de execução em segundos.
 */
public record ResultadoAlgoritmo(
  long custo,
  double tempoSegundos
) {
  // O 'record' em Java 17+ automaticamente cria o construtor,
  // os getters (custo() e tempoSegundos()),
  // e os métodos equals(), hashCode() e toString() para nós.
  // Não precisamos de mais nada aqui.
}