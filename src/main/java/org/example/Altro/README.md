# PokemonBot

## Descrizione

Il bot che ho progettato si occupa di gestire dei pokemon tramite i seguenti commands:

- Generare pokemon casuali
- Catturare pokemon e salvarli in un inventario personale
- Visualizzare informazioni su pokemon richiesti
- Consultare pokemon per tipo, abilità o evoluzioni
- Tenere conto dei comandi usati dall'utente
- Comando /help per avere una lista dei comandi utilizzabili

Il progetto è sviluppato con Maven, utilizza SQLite e la libreria telegrambots per interagire con Telegram.

## API

Il bot utilizza la PokéAPI per ottenere dati sui Pokémon:

- URL: https://pokeapi.co/
- Dati ottenibili: nome, tipo, immagine, abilità, evoluzioni.
