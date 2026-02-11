# 🎬 Sistema di Prenotazione Cinema (Backend API)

 Questa è una RESTful API costruita con **Java** e **Spring Boot** che gestisce il ciclo di vita di un cinema multisala: dalla gestione dei film e delle sale, alla programmazione degli spettacoli, fino alla prenotazione dei biglietti con controllo della capienza in tempo reale.

## 🚀 Tecnologie Utilizzate

* **Java 21**: Linguaggio di programmazione.
* **Spring Boot**: Framework per la creazione di microservizi e API REST.
* **Docker & Docker Compose**: Per la containerizzazione del database PostgreSQL.
* **PostgreSQL**: Database relazionale per la persistenza dei dati.
* **Spring Data JPA (Hibernate)**: Per la gestione dell'ORM e delle query database.
* **OpenAPI / Swagger**: Per la documentazione automatica e il testing delle API.
* **Lombok**: Per ridurre il codice boilerplate (Getter/Setter/Costruttori).

## ✨ Funzionalità Principali

* **Gestione Film**: Inserimento e recupero del catalogo film.
* **Gestione Sale**: Creazione di sale cinematografiche con capienza specifica.
* **Pianificazione Spettacoli**: Creazione di proiezioni collegando un Film a una Sala in un orario specifico (Relazione One-to-Many).
* **Sistema di Prenotazione Intelligente**:
    * Gli utenti possono prenotare posti per uno spettacolo.
    * **Controllo Capienza**: Il sistema calcola automaticamente i posti residui sottraendo le prenotazioni esistenti dalla capienza della sala.
    * **Gestione Errori**: Restituisce messaggi di errore chiari (HTTP 400) se si tenta di prenotare più posti di quelli disponibili.

## 🛠️ Requisiti

Per eseguire questo progetto in locale hai bisogno di:
* Java 21 SDK installato.
* Docker Desktop (o Docker Engine) attivo.

## 📦 Installazione e Avvio

1.  **Clona il repository**:
    ```bash
    git clone [https://github.com/tuo-username/sistema-prenotazioni-cinema.git](https://github.com/tuo-username/sistema-prenotazioni-cinema.git)
    cd sistema-prenotazioni-cinema
    ```

2.  **Avvia il Database (Docker)**:
    Il progetto include un file `compose.yaml` pronto all'uso.
    ```bash
    docker compose up -d
    ```
    *Questo avvierà un container PostgreSQL sulla porta 5432 (o 5433 se configurata diversamente).*

3.  **Avvia l'Applicazione**:
    Puoi usare il wrapper Maven incluso:
    ```bash
    ./mvnw spring-boot:run
    ```
    (Su Windows: `mvnw.cmd spring-boot:run`)

4.  **Accedi alla Documentazione API**:
    Una volta avviato, vai al seguente indirizzo per provare le API:
    👉 [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## 🔌 API Endpoints (Esempi)

### 1. Inserisci un Film
**POST** `/api/films`
```json
{
  "titolo": "Inception",
  "genere": "Fantascienza",
  "durataMinuti": 148,
  "descrizione": "Un ladro che ruba segreti onirici..."
}