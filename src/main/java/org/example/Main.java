package org.example;

import org.example.bot.PokemonBot;
import org.example.config.BotConfig;
import org.example.Database.Database;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

public class Main {
    public static void main(String[] args) {

        Database.init();

        String botToken = BotConfig.get("BOT_TOKEN");

        try (TelegramBotsLongPollingApplication app = new TelegramBotsLongPollingApplication()) {
            app.registerBot(botToken, new PokemonBot());

            System.out.println("Bot funzionante");
            System.out.println("Database funzionante");
            System.out.println("Scrivi qualcosa");
            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("Errore");
            e.printStackTrace();
        }
    }
}
