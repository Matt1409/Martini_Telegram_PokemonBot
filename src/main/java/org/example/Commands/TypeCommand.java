package org.example.Commands;
import org.example.Altro.PokeApi;
import org.example.Database.Database;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import java.util.List;
import java.util.stream.Collectors;

public class TypeCommand extends StartCommand {
    public void run(TelegramClient client, Update update) {
        String type = update.getMessage().getText().replace("/tipo", "").trim();
        if (type.isEmpty()) {
            send(client, update, """
                Tipi disponibili: Fire, Water, Grass, Electric, Psychic, Fighting, Ghost, Steel, Dragon, Fairy, Colorless
                Esempio: /tipo Fairy
                """);
            return;
        }

        Database.incrementCommandUsage("/tipo");
        Database.saveTypeSearch(type, update.getMessage().getFrom().getId());

        List<String> pokemonList = PokeApi.getPokemonByType(type)
                .stream().map(p -> p.name + " (" + p.type + ")").collect(Collectors.toList());

        if (pokemonList.isEmpty()) {
            send(client, update, "Nessun pokemon trovato");
            return;
        }

        String msg = "Pokemon di tipo " + type + ":\n\n" + String.join("\n", pokemonList);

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
