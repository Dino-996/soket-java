package it.esempi.soket;

import it.esempi.soket.client.Client;
import it.esempi.soket.modello.Costanti;
import it.esempi.soket.server.Server;

public class App {

    public static void main(String[] args) {

        // Avvio del Server in un Thread separato
        Thread threadServer = new Thread(() -> {
            System.out.println("Avvio del server...");
            new Server().avvia(Costanti.PORT);
        });
        threadServer.start();
        
        aspetta(1000);
        
        // Avvio del primo Client
        System.out.println("Avvio del primo client");
        Thread client1Thread = new Thread(()->{
            new Client().connetti(Costanti.HOSTNAME, Costanti.PORT);
        });
        client1Thread.start();
        
        aspetta(1000);
        
//        // Avvio del secondo Client
//        System.out.println("Avvio del secondo client");
//        Thread client2Thread = new Thread(()->{
//            new Client().connetti(Costanti.HOSTNAME, Costanti.PORT);
//        });
//        client2Thread.start();
//        
//        aspetta(1000);
        
        System.out.println("Server e client avviati!");
        System.out.println("Ora puoi scrivere messaggi in entrambe le finestre client");
    }

    private static void aspetta(int millisecondi) {
        try {
            Thread.sleep(millisecondi);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
