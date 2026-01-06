package org.example.bot;

import org.example.Commands.*;
import org.example.config.BotConfig;
import org.example.Altro.PokeApi;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

public class PokemonBot implements LongPollingSingleThreadUpdateConsumer {

    private final OkHttpTelegramClient client;

    public PokemonBot() {
        this.client = new OkHttpTelegramClient(BotConfig.get("BOT_TOKEN"));
    }

    @Override
    public void consume(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return;

        String text = update.getMessage().getText();
        long userId = update.getMessage().getFrom().getId();


        if (text.startsWith("/random"))
            new RandomCommand().run(client, update);
        else if (text.startsWith("/cattura"))
            new CaptureCommand().run(client, update);
        else if (text.startsWith("/inventario"))
            new InventoryCommand().run(client, update);
        else if (text.startsWith("/pokemon"))
            new PokemonCommand().run(client, update);
        else if (text.startsWith("/tipo"))
            new TypeCommand().run(client, update);
        else if (text.startsWith("/ability"))
            new AbilityCommand().run(client, update);
        else if (text.startsWith("/evoluzione"))
            new EvolutionCommand().run(client, update);
        else if (text.startsWith("/help"))
            new HelpCommand().run(client, update);
    }

}

