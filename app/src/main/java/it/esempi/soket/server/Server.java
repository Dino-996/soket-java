package it.esempi.soket.server;

import it.esempi.soket.client.GestoreClient;
import java.io.*;
import java.net.*;

/**
 * Server TCP di esempio che accetta connessioni multiple
 */
public class Server {

    /**
     * Avvia il server sulla porta specificata
     * @param porta
     */
    public void avvia(int porta) {
        try {
            ServerSocket serverSocket = new ServerSocket(porta);
            System.out.println("Server avviato sulla porta " + porta);

            // Accetta connessioni dai client
            accettaConnessioni(serverSocket);

            serverSocket.close();

        } catch (IOException e) {
            System.err.println("Errore del server: " + e.getMessage());
        }
    }

    /**
     * Accetta connessioni dai client in loop infinito
     */
    private void accettaConnessioni(ServerSocket serverSocket) throws IOException {
        // Loop infinito per accettare client
        for (;;) {
            Socket clientSocket = serverSocket.accept();
            String indirizzoClient = clientSocket.getInetAddress().getHostAddress();
            System.out.println("Nuovo client connesso: " + indirizzoClient);

            // Crea un thread separato per ogni client
            GestoreClient gestore = new GestoreClient(clientSocket);
            gestore.start();
        }
    }
}
