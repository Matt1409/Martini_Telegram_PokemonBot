package org.example.Commands;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class HelpCommand extends StartCommand {
    @Override
    public void run(TelegramClient client, Update update) {

        String helpMessage = """
            Lista dei comandi disponibili:
            
            /start – Avvia il bot
            /pokemon <nome> – Info su un Pokemon
            /ability <nome> – Abilità di un pokemon
            /evoluzione <nome> – Mostra le evoluzioni
            /random – Pokemon casuale
            /cattura – Cattura un pokemon
            /inventario – Pokemon catturati
            /tipo <tipo> – Pokemon di un tipo specifico
            """;

        try {
            client.execute(
                    SendMessage.builder()
                            .chatId(update.getMessage().getChatId())
                            .text(helpMessage)
                            .build()
            );
        } catch (Exception e) {
            System.err.println("Errore " + e.getMessage());
        }
    }
}
