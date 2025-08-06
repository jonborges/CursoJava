package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.PriorityQueue;
import java.util.Queue;

// Quando usar Queue:
// Use Queue quando precisar de uma estrutura de dados que siga a lógica FIFO (First In First Out),
// ideal para filas de processamento, filas de atendimento, ou tarefas em ordem de chegada.

// Dicas sobre PriorityQueue:
// 1. PriorityQueue é uma implementação de Queue que ordena seus elementos conforme sua ordem natural
//    ou um Comparator fornecido.
// 2. Não garante ordem de inserção, mas sim a ordem de prioridade dos elementos.
// 3. O método poll() remove e retorna o elemento com a maior prioridade (menor valor na ordem natural).
// 4. É útil para sistemas que precisam processar itens prioritariamente, como gerenciadores de tarefas,
//    simuladores, etc.
// 5. Não permite elementos nulos.
// 6. Se você precisa de uma fila simples sem prioridade, pode usar LinkedList como Queue.

public class QueueTest01 {
    public static void main(String[] args) {
        Queue<String> fila = new PriorityQueue<>();
        fila.add("C");
        fila.add("A");
        fila.add("B");

        while (!fila.isEmpty()) {
            System.out.println(fila.poll());
        }
    }
}
