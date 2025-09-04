package it.esempi.soket.client;

import java.io.*;
import java.net.*;

/**
 * Client TCP di esempio per comunicare con un server
 */
public class Client {
    
    /**
     * Si connette al server e gestisce la comunicazione
     */
    public void connetti(String hostname, int porta) {
        try {
            // Crea la connessione
            Socket socket = new Socket(hostname, porta);
            System.out.println("Connesso al server");
            
            // Avvia la comunicazione
            comunicaConServer(socket);
            
            // Chiude la connessione
            socket.close();
            
        } catch (UnknownHostException e) {
            System.err.println("Server non trovato: " + hostname);
        } catch (IOException e) {
            System.err.println("Errore di connessione: " + e.getMessage());
        }
    }
    
    /**
     * Gestisce lo scambio di messaggi con il server
     */
    private void comunicaConServer(Socket socket) throws IOException {
        // Prepara i canali di comunicazione
        PrintWriter inviaAlServer = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader riceviDalServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedReader inputUtente = new BufferedReader(new InputStreamReader(System.in));
        
        // Loop di comunicazione
        String messaggio;
        while ((messaggio = inputUtente.readLine()) != null) {
            inviaAlServer.println(messaggio);
            String risposta = riceviDalServer.readLine();
            System.out.println(risposta);
        }
        
        // Chiude i canali
        inviaAlServer.close();
        riceviDalServer.close();
        inputUtente.close();
    }
}
