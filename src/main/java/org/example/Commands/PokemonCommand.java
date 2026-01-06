package org.example.Commands;

import org.example.Altro.PokeApi;
import org.example.Database.Database;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class PokemonCommand extends StartCommand {

    public void run(TelegramClient client, Update update) {
        String input = update.getMessage().getText().replace("/pokemon", "").trim();
        if (input.isEmpty()) {
            send(client, update, "Esempio: /pokemon Eevee");
            return;
        }

        var p = PokeApi.getPokemonByName(input);
        if (p == null) {
            send(client, update, "Pokemon non trovato");
            return;
        }

        Database.incrementCommandUsage("/pokemon");

        String msg = "Informazioni pokemon:\n\n" +
                "Nome: " + p.name + "\n" +
                "Tipo: " + p.type + "\n" +
                "Immagine: " + p.imageUrl;

        try {
            client.execute(SendMessage.builder()
                    .chatId(update.getMessage().getChatId())
                    .text(msg)
                    .build());
        } catch (Exception e) {
            System.err.println("Errore " + e.getMessage());
        }
    }
}
