package org.example.Commands;

import org.example.Altro.PokeApi;
import org.example.Database.Database;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class CaptureCommand extends StartCommand {

    public void run(TelegramClient client, Update update) {
        var p = PokeApi.getRandomPokemon();
        if (p == null) {
            send(client, update, "Errore");
            return;
        }

        Database.saveCapturedPokemon(update.getMessage().getFrom().getId(), p.name, p.type, p.imageUrl);
        Database.incrementCommandUsage("/cattura");

        String msg = "Ecco il tuo pokemon catturato: \n\n" +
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
