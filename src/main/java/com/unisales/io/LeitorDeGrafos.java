package com.unisales.io;

import com.unisales.model.Grafo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class LeitorDeGrafos {

  public Grafo lerArquivo(String nomeArquivoNoResources) throws IOException {
    Grafo grafo = null;

    try (InputStream is = getResourceAsStream(nomeArquivoNoResources);
         BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

      String linha;
      while ((linha = reader.readLine()) != null) {
        linha = linha.trim();

        if (linha.isEmpty()) continue;

        char tipoLinha = linha.charAt(0);

        switch (tipoLinha) {
          case 'c':
            continue;

          case 'p':
            String[] partesProblema = linha.split("\\s+");
            if (partesProblema.length >= 4) {
              int numVertices = Integer.parseInt(partesProblema[2]);
              int numArestas = Integer.parseInt(partesProblema[3]);
              grafo = new Grafo(numVertices, numArestas);
            }
            break;

          case 'a':
            if (grafo == null) {
              throw new IOException("Arquivo .gr mal formatado: 'a' encontrado antes de 'p'");
            }

            String[] partesAresta = linha.split("\\s+");
            if (partesAresta.length >= 4) {
              int origem = Integer.parseInt(partesAresta[1]);
              int destino = Integer.parseInt(partesAresta[2]);
              long peso = Long.parseLong(partesAresta[3]);
              grafo.adicionarAresta(origem, destino, peso);
            }
            break;

          default:
            continue;
        }
      }

    } catch (Exception e) {
      throw new IOException("Falha ao ler ou analisar o arquivo do grafo: " + nomeArquivoNoResources, e);
    }

    if (grafo == null) {
      throw new IOException("Não foi possível criar o grafo. A linha 'p' (problema) foi encontrada?");
    }

    return grafo;
  }

  private InputStream getResourceAsStream(String nomeArquivo) throws IOException {
    ClassLoader classLoader = LeitorDeGrafos.class.getClassLoader();
    InputStream inputStream = classLoader.getResourceAsStream(nomeArquivo);

    if (inputStream == null) {
      throw new IOException("Recurso não encontrado no classpath: " + nomeArquivo);
    }
    return inputStream;
  }
}