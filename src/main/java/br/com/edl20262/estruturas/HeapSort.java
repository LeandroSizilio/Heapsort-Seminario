package br.com.edl20262.estruturas;

import java.util.Comparator;

public class HeapSort {

    // ---------- versao didatica: vetor de int, ordem crescente ----------

    public static void ordenar(int[] v) {
        int n = v.length;

        // Fase 1: transforma o vetor em um max heap (de baixo para cima)
        for (int i = n / 2 - 1; i >= 0; i--) {
            descer(v, i, n);
        }

        // Fase 2: o maior (raiz) vai para o fim; o heap encolhe 1 posicao
        for (int fim = n - 1; fim > 0; fim--) {
            trocar(v, 0, fim);
            descer(v, 0, fim);
        }
    }

    private static void descer(int[] v, int i, int tamanho) {
        while (2 * i + 1 < tamanho) {
            int filho = 2 * i + 1;
            int direito = filho + 1;
            if (direito < tamanho && v[direito] > v[filho])
                filho = direito;
            if (v[i] >= v[filho]) break;
            trocar(v, i, filho);
            i = filho;
        }
    }

    private static void trocar(int[] v, int a, int b) {
        int aux = v[a];
        v[a] = v[b];
        v[b] = aux;
    }

    // ---------- versao generica: qualquer tipo + Comparator ----------
    // Ordena de forma que, no final, quem "vem antes" pela regra fica no inicio.

    public static <T> void ordenar(T[] v, Comparator<? super T> ordem) {
        int n = v.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            descer(v, i, n, ordem);
        }

        for (int fim = n - 1; fim > 0; fim--) {
            trocar(v, 0, fim);
            descer(v, 0, fim, ordem);
        }
    }

    private static <T> void descer(T[] v, int i, int tamanho, Comparator<? super T> ordem) {
        while (2 * i + 1 < tamanho) {
            int filho = 2 * i + 1;
            int direito = filho + 1;
            // escolhe o filho que vem DEPOIS na ordem (topo = o ultimo da fila)
            if (direito < tamanho && ordem.compare(v[direito], v[filho]) > 0)
                filho = direito;
            if (ordem.compare(v[i], v[filho]) >= 0) break;
            trocar(v, i, filho);
            i = filho;
        }
    }

    private static <T> void trocar(T[] v, int a, int b) {
        T aux = v[a];
        v[a] = v[b];
        v[b] = aux;
    }
}
