package br.com.edl20262.aplicacoes.lanche;

import br.com.edl20262.estruturas.HeapSort;
import java.util.Comparator;
import java.util.Scanner;

public class FilaLanche {

    static class Aluno {
        int id;
        int prioritario;   // 1 = atendimento prioritario, 0 = comum
        int minutos;       // minutos ate a proxima aula
        int chegada;       // posicao na fila (0, 1, 2, ...)

        Aluno(int id, int prioritario, int minutos, int chegada) {
            this.id = id;
            this.prioritario = prioritario;
            this.minutos = minutos;
            this.chegada = chegada;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int lanches = scanner.nextInt();

        if (n == 0 || lanches == 0) {
            System.out.println("NINGUEM");
            scanner.close();
            return;
        }

        Aluno[] fila = new Aluno[n];
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            int prioritario = scanner.nextInt();
            int minutos = scanner.nextInt();
            fila[i] = new Aluno(id, prioritario, minutos, i);
        }

        // regra: prioritario primeiro; depois menos minutos; empate -> quem chegou antes
        Comparator<Aluno> ordem = (a, b) -> {
            if (a.prioritario != b.prioritario) {
                return Integer.compare(b.prioritario, a.prioritario);
            }
            if (a.minutos != b.minutos) {
                return Integer.compare(a.minutos, b.minutos);
            }
            return Integer.compare(a.chegada, b.chegada);
        };

        HeapSort.ordenar(fila, ordem);

        int atendidos = Math.min(lanches, n);
        StringBuilder saida = new StringBuilder();
        for (int i = 0; i < atendidos; i++) {
            saida.append(fila[i].id).append('\n');
        }
        System.out.print(saida);

        scanner.close();
    }
}
