package academy.devdojo.maratonajava.javacore.ZZFthreads.dominio;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Members {
    // Fila de e-mails com capacidade máxima de 10
    private final Queue<String> emails = new ArrayBlockingQueue<>(10);

    // Flag para indicar se o sistema ainda está aceitando e-mails
    private boolean open = true;

    // Retorna se o sistema ainda está aberto para novos e-mails
    public boolean isOpen() {
        return open;
    }

    // Retorna a quantidade de e-mails pendentes
    public int pendingEmails() {
        synchronized (emails) {
            return emails.size();
        }
    }

    // Adiciona um e-mail na fila e notifica as threads que estão esperando
    public void addMemberEmail(String email) {
        synchronized (this.emails) {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " Adicionou um email na lista");
            this.emails.add(email);
            this.emails.notifyAll(); // Acorda todas as threads que estão esperando
        }
    }

    // Recupera um e-mail da fila; espera se a fila estiver vazia
    public String retrieveEmail() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " checking if there are emails");
        synchronized (this.emails) {
            while (this.emails.size() == 0) {
                if (!open) return null; // Se fechado e vazio, retorna null
                System.out.println(Thread.currentThread().getName() + " Não tem email disponível na lista, entrando em modo de espera");
                this.emails.wait(); // Espera até que haja um novo e-mail
            }
        }
        return this.emails.poll(); // Retira o e-mail da fila
    }

    // Fecha o sistema e avisa todas as threads que estão esperando
    public void close() {
        open = false;
        synchronized (this.emails) {
            System.out.println(Thread.currentThread().getName() + " Notificando todo mundo que não estamos mais pegando emails");
            this.emails.notifyAll(); // Notifica quem está esperando
        }
    }

    /*
     * EXPLICAÇÃO DETALHADA:
     *
     * Essa classe 'Members' gerencia uma fila limitada de e-mails, onde várias threads podem
     * adicionar e-mails (produtores) e outras threads podem consumir esses e-mails (consumidores).
     *
     * A fila 'emails' é do tipo ArrayBlockingQueue com capacidade fixa de 10, que garante um limite máximo de armazenamento.
     *
     * O atributo 'open' indica se a fila ainda está aberta para receber e-mails.
     *
     * Para evitar problemas de concorrência, os métodos que acessam/modificam a fila utilizam o bloco 'synchronized' no objeto 'emails',
     * garantindo que apenas uma thread mexa na fila por vez.
     *
     * Quando uma thread quer adicionar um e-mail, ela chama 'addMemberEmail', que coloca o e-mail na fila e usa 'notifyAll' para acordar
     * qualquer thread que esteja esperando por e-mails para consumir.
     *
     * Quando uma thread quer consumir um e-mail, ela chama 'retrieveEmail'. Se a fila estiver vazia, ela entra em espera usando 'wait' até
     * que um novo e-mail seja adicionado. Se o sistema estiver fechado ('open == false') e a fila vazia, ela retorna null para indicar que
     * não há mais e-mails para processar.
     *
     * O método 'close' serve para fechar a fila, definindo 'open' como falso, e notificar todas as threads que estejam esperando para que
     * possam parar a espera e encerrar seu trabalho adequadamente.
     *
     * Essa abordagem permite que múltiplas threads trabalhem juntas de forma sincronizada, produzindo e consumindo e-mails sem conflitos,
     * usando os mecanismos nativos de sincronização e comunicação entre threads do Java (wait/notify).
     */
}
