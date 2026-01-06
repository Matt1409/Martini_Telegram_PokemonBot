package org.example.Commands;

import org.example.Altro.PokeApi;
import org.example.Database.Database;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.List;

public class EvolutionCommand extends StartCommand {

    public void run(TelegramClient client, Update update) {
        String name = update.getMessage().getText().replace("/evoluzione", "").trim();

        if (name.isEmpty()) {
            send(client, update, "Esempio: /evoluzione Eevee");
            return;
        }

        List<String> evolutions = PokeApi.getEvolutions(name);
        if (evolutions.isEmpty()) {
            send(client, update, "Il pokemon non ha evoluzioni precedenti o successive");
            return;
        }

        Database.incrementCommandUsage("/evoluzione");

        String msg = "Evoluzioni di " + name + ":\n" + String.join(" → ", evolutions);

        try {
            client.execute(SendMessage.builder()
                    .chatId(update.getMessage().getChatId())
                    .text(msg)
                    .build());
        } catch (Exception e) {
            System.err.println("Errore EvolutionCommand: " + e.getMessage());
        }
    }
}
