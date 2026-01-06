package org.example.Commands;

import org.example.Database.Database;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.List;

public class InventoryCommand extends StartCommand {

    public void run(TelegramClient client, Update update) {
        long userId = update.getMessage().getFrom().getId();
        List<String> pokemonList = Database.getUserPokemon(userId);

        Database.incrementCommandUsage("/inventario");

        if (pokemonList.isEmpty()) {
            send(client, update, "Inventario vuoto, cattura un pokemon prima");
            return;
        }

        StringBuilder msg = new StringBuilder("Ecco il tuo inventario:\n\n");
        for (int i = 0; i < pokemonList.size(); i++) {
            msg.append(i + 1).append(". ").append(pokemonList.get(i)).append("\n");
        }

        try {
            client.execute(SendMessage.builder()
                    .chatId(update.getMessage().getChatId())
                    .text(msg.toString())
                    .build());
        } catch (Exception e) {
            System.err.println("Errore " + e.getMessage());
        }
    }
}
