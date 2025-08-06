package academy.devdojo.maratonajava.javacore.ZZFthreads.service;

import academy.devdojo.maratonajava.javacore.ZZFthreads.dominio.Members;

public class EmailDeliveryService implements Runnable {
    private final Members members;

    // Construtor que recebe o objeto Members (a fila de e-mails)
    public EmailDeliveryService(Members members) {
        this.members = members;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " starting to deliver emails...");

        // Enquanto a fila estiver aberta ou ainda houver e-mails pendentes
        while (members.isOpen() || members.pendingEmails() > 0) {
            try {
                // Tenta recuperar um e-mail da fila
                String email = members.retrieveEmail();

                // Se não houver e-mail (retornou null), volta para o começo do loop
                if (email == null) continue;

                // Simula envio do e-mail com uma pausa
                System.out.println(threadName + " enviando email para " + email);
                Thread.sleep(2000); // Espera 2 segundos (simulando envio)
                System.out.println(threadName + " enviou email com sucesso para " + email);

            } catch (InterruptedException e) {
                e.printStackTrace(); // Exibe erro caso a thread seja interrompida
            }
        }

        // Quando a fila estiver fechada e vazia
        System.out.println("Todos os emails foram enviados com sucesso!");
    }

    /*
     * EXPLICAÇÃO DETALHADA:
     *
     * Essa classe implementa a interface Runnable, ou seja, representa uma tarefa que pode ser
     * executada por uma thread.
     *
     * Ela simula um "serviço de entrega de e-mails", consumindo e-mails da fila gerenciada pela
     * classe Members.
     *
     * No método run(), a thread entra em um loop contínuo que só termina quando:
     *   1. O sistema de e-mails estiver fechado (members.isOpen() == false) E
     *   2. Não houver mais e-mails pendentes (members.pendingEmails() == 0)
     *
     * Dentro do loop:
     * - A thread tenta recuperar um e-mail usando retrieveEmail().
     * - Se o método retornar null (indicando que a fila está vazia e fechada), o loop continua.
     * - Caso contrário, o e-mail é processado com uma pausa de 2 segundos (Thread.sleep(2000)),
     *   simulando o tempo de envio do e-mail.
     *
     * Ao final, quando a fila estiver completamente vazia e fechada, a thread imprime uma mensagem
     * indicando que todos os e-mails foram enviados.
     *
     * Essa classe é normalmente usada em conjunto com várias threads que consomem e-mails ao mesmo tempo,
     * mostrando como um sistema multi-thread pode tratar filas de tarefas de forma eficiente e sincronizada.
     */
}
