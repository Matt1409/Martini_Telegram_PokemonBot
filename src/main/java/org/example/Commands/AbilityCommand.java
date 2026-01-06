package org.example.Commands;

import org.example.Altro.PokeApi;
import org.example.Database.Database;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class AbilityCommand extends StartCommand {

    public void run(TelegramClient client, Update update) {
        String name = update.getMessage().getText().replace("/ability", "").trim();

        if (name.isEmpty()) {
            send(client, update, "Esempio: /ability Pikachu");
            return;
        }

        var p = PokeApi.getPokemonByName(name);
        if (p == null || p.abilities.isEmpty()) {
            send(client, update, "Abilità del pokemon non trovata: " + name);
            return;
        }

        Database.incrementCommandUsage("/ability");

        String msg = "Abilità del pokemon " + p.name + ":\n" + String.join(", ", p.abilities);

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
