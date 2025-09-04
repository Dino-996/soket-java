package it.esempi.soket.client;

import java.io.*;
import java.net.*;

/**
 * Classe che gestisce la comunicazione con un singolo client
 */
public class GestoreClient extends Thread {
    private final Socket clientSocket;
    
    public GestoreClient(Socket socket) {
        this.clientSocket = socket;
    }
    
    /**
     * Gestisce la comunicazione con il client
     */
    @Override
    public void run() {
        try {
            // Prepara i canali di comunicazione
            BufferedReader riceviDalClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter inviaAlClient = new PrintWriter(clientSocket.getOutputStream(), true);
            
            // Comunica con il client
            comunicaConClient(riceviDalClient, inviaAlClient);
            
            // Chiude i canali
            riceviDalClient.close();
            inviaAlClient.close();
            
        } catch (IOException e) {
            System.err.println("Errore nella comunicazione: " + e.getMessage());
        } finally {
            chiudiConnessione();
        }
    }
    
    /**
     * Gestisce lo scambio di messaggi con il client
     */
    private void comunicaConClient(BufferedReader riceviDalClient, PrintWriter inviaAlClient) throws IOException {
        // Loop di comunicazione - continua finché il client non si disconnette
        String messaggio;
        while ((messaggio = riceviDalClient.readLine()) != null) {
            String risposta = "Il server ha ricevuto il tuo messaggio: " + messaggio;
            inviaAlClient.println(risposta);
        }
    }
    
    /**
     * Chiude la connessione con il client
     */
    private void chiudiConnessione() {
        try {
            String indirizzo = clientSocket.getInetAddress().getHostAddress();
            clientSocket.close();
            System.out.println("Client disconnesso: " + indirizzo);
        } catch (IOException e) {
            System.err.println("Errore nella chiusura: " + e.getMessage());
        }
    }
}
