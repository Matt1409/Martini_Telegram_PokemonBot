package org.example;

import org.example.bot.PokemonBot;
import org.example.config.BotConfig;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

public class Main {
    public static void main(String[] args) {
        String botToken = BotConfig.get("BOT_TOKEN");

        try (TelegramBotsLongPollingApplication app = new TelegramBotsLongPollingApplication()) {
            app.registerBot(botToken, new PokemonBot());  // ⚠️ due parametri: token + bot instance
            System.out.println("Bot funzionante");
            System.out.println("Database funzionante");
            System.out.println("Scrivi qualcosa :)");
            Thread.currentThread().join();
        } catch (Exception e) {
            System.err.println("Errore nell'avvio del bot:");
            e.printStackTrace();
        }
    }
}
