# ☕ Socket Java - Chat Client-Server

Questo progetto è una semplice implementazione di una chat testuale client-server realizzata in Java, utilizzando i **socket** per la comunicazione di rete. È un esempio didattico per comprendere come funziona una socket e i concetti base del networking.

---

## 🚀 Come Funziona

Il sistema è composto da due componenti principali che comunicano tra loro:

1.  **`Server.java`**
    * Si mette in ascolto su una porta specifica (in questo caso, la porta `12345`).
    * Attende la connessione da parte di un client.
    * Una volta stabilita la connessione, crea due thread: uno per ricevere i messaggi dal client e uno per inviare i messaggi al client.
    * Stampa a video i messaggi ricevuti e inoltra quelli inviati dalla console del server.

 La classe **`Server.java`** è multi-thread, capace di gestire più connessioni in entrata. È possibile testarne il funzionamento decommentando il codice di avvio del secondo Client nella classe **`App.java`**.

2.  **`Client.java`**
    * Si connette all'indirizzo IP (`localhost`) e alla porta del server (`12345`).
    * Una volta connesso, permette all'utente di inviare messaggi tramite la console.
    * Riceve e stampa a video i messaggi provenienti dal server.

 La classe **`Connessione.java`** gestisce la logica di invio e ricezione dei messaggi attraverso i socket, astraendo la complessità per le classi Client e Server.

---

## 🛠️ Tecnologie Utilizzate

* **Java**: Il linguaggio di programmazione principale.
* **Java Socket**: Per la comunicazione di rete TCP.
* **Java Thread**: Per gestire la comunicazione in modo asincrono (invio e ricezione simultanei).

---

## 📋 Prerequisiti

Per compilare ed eseguire il progetto, è necessario avere installato:

* **Java Development Kit (JDK)** versione 8 o successiva.

---

## ▶️ Esecuzione

È possibile eseguire il progetto direttamente da un qualsiasi terminale o prompt dei comandi.

### 1. Clona il Repository
Clona questo repository sulla tua macchina locale.
```sh
git clone https://github.com/Dino-996/soket-java.git
cd soket-java
```

### 2. Avvia il Server e il/i Client

```sh
java App
```
