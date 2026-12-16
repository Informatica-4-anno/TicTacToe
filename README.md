# Tic Tac Toe in due fasi (JavaFX)

Variante del classico Tris, realizzata in Java con JavaFX e organizzata secondo il pattern **MVC**. Il progetto nasce a scopo didattico: la logica di gioco è completamente separata dall'interfaccia grafica.

## Regole del gioco

Il gioco si svolge su una griglia 3x3 e si divide in due fasi.

1. **Fase 1 - Posizionamento.** I giocatori X e O, a turno (inizia X), piazzano una pedina alla volta su una casella libera. Ognuno ha 3 pedine.
2. **Fase 2 - Spostamento.** Dopo che entrambi hanno piazzato le 3 pedine, a ogni turno il giocatore sceglie una delle proprie pedine e la sposta in una casella libera **adiacente**. L'adiacenza include anche le diagonali (8 direzioni). Cliccando di nuovo sulla pedina selezionata si annulla la scelta.

Vince chi realizza per primo un tris (riga, colonna o diagonale), in qualsiasi fase. Non è previsto il pareggio.

## Funzionalita

- Interfaccia grafica con griglia di pulsanti e indicazione del turno.
- Solo le celle valide per la mossa corrente sono abilitate.
- La pedina selezionata in fase 2 viene colorata in rosso.
- Le celle del tris vincente vengono evidenziate in verde.
- Alla vittoria si apre una finestra di dialogo con il giocatore vincitore.
- Pulsante "Nuova partita" per ricominciare.

## Requisiti

- JDK 23 o superiore (richiesto da JavaFX 25).
- Maven 3.9 o superiore (oppure Eclipse con m2e).
- JavaFX 25.0.5.1, scaricato automaticamente da Maven.

La versione di Java usata dal compilatore si imposta nella proprieta `maven.compiler.release` del `pom.xml`.

## Avvio

Da riga di comando, nella cartella del progetto:

```
mvn javafx:run
```

Da Eclipse:

1. **File > Import > Maven > Existing Maven Projects** e selezionare la cartella del progetto.
2. Tasto destro sul progetto, **Run As > Maven build...**, goal `javafx:run`.

### Avvisi sul native access

Il `pom.xml` passa a JavaFX l'opzione `--enable-native-access=javafx.graphics`, che evita l'avviso dei JDK recenti sui metodi nativi. Se l'avviso compare ancora lanciando da Eclipse, aggiungere `--enable-native-access=ALL-UNNAMED` nel campo *VM options* della scheda *JRE* della Run Configuration Maven. Questo secondo avviso riguarda il runtime Maven di Eclipse e non il gioco.

## Struttura del progetto

```
src/main/java/
├── module-info.java
└── it/tictactoe/
    ├── App.java                      Avvio e collegamento di model, view e controller
    ├── model/
    │   ├── Board.java                Regole, stato della partita, tris vincente
    │   ├── Player.java               Giocatori X e O
    │   ├── GameStatus.java           PHASE1, PHASE2, WON
    │   └── MoveStatus.java           Sotto-fase del turno in fase 2
    ├── view/
    │   └── GameView.java             Griglia, etichetta di stato, dialog
    └── controller/
        └── GameController.java      Collega eventi della vista e stato del model
```

## Architettura MVC

| Livello | Classe | Responsabilita |
|---|---|---|
| Model | `Board` | Contiene tutte le regole: validita delle mosse, adiacenza, turni, rilevamento del tris. Non dipende da JavaFX. |
| View | `GameView` | Disegna la griglia e riceve i clic. Non conosce le regole di gioco ne il model. |
| Controller | `GameController` | Inoltra i clic al model con `play(r, c)`, poi legge lo stato e aggiorna la vista. |

Il model e testabile senza avviare JavaFX.

## Possibili sviluppi

- Test unitari JUnit per `Board`.
- Regola di pareggio (limite di mosse o ripetizione della posizione).
- Avversario controllato dal computer.

## Licenza

Da definire.
