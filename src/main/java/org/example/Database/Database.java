package org.example.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private static final String URL = "jdbc:sqlite:bot.db";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            throw new RuntimeException("SQLite non funziona :/", e);
        }
    }

    public static void init() {
        try (Connection c = connect(); Statement s = c.createStatement()) {

            //Utenti
            s.execute("""
                CREATE TABLE IF NOT EXISTS users(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    telegram_id TEXT UNIQUE,
                    username TEXT,
                    first_name TEXT,
                    registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                );
            """);

            // Per i comandi
            s.execute("""
                CREATE TABLE IF NOT EXISTS command_usage(
                    command TEXT PRIMARY KEY,
                    count INTEGER DEFAULT 0
                );
            """);

            // Carte
            s.execute("""
                CREATE TABLE IF NOT EXISTS searched_cards(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    card TEXT NOT NULL,
                    telegram_id TEXT,
                    searched_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY(telegram_id) REFERENCES users(telegram_id)
                );
            """);

            // Tipi
            s.execute("""
                CREATE TABLE IF NOT EXISTS type_searches(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    type TEXT NOT NULL,
                    telegram_id TEXT,
                    searched_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY(telegram_id) REFERENCES users(telegram_id)
                );
            """);

            System.out.println("Database funzionante");

        } catch (Exception e) {
            System.err.println("Errore");
            e.printStackTrace();
        }
    }

    // Serve per aumentare il contatore quando si usa un comando
    public static void incrementCommandUsage(String command) {
        String sql = """
            INSERT INTO command_usage(command, count) VALUES(?, 1)
            ON CONFLICT(command) DO UPDATE SET count = count + 1
        """;

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, command);
            ps.execute();
        } catch (Exception e) {
            System.err.println("⚠️ Errore incremento comando: " + e.getMessage());
        }
    }

    public static void saveCapturedPokemon(long telegramId, String name, String type, String imageUrl) {
        String sql = "INSERT INTO captured_pokemon(telegram_id, name, type, image_url) VALUES(?, ?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, String.valueOf(telegramId));
            ps.setString(2, name);
            ps.setString(3, type);
            ps.setString(4, imageUrl);
            ps.execute();
        } catch (Exception e) {
            System.err.println("⚠️ Errore salvataggio pokemon catturato: " + e.getMessage());
        }
    }


    public static List<String> getUserPokemon(long telegramId) {
        List<String> list = new ArrayList<>();
        String sql = "SELECT name FROM captured_pokemon WHERE telegram_id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, String.valueOf(telegramId));
            ResultSet rs = ps.executeQuery();
            while (rs.next())
                list.add(rs.getString("name"));
        } catch (Exception e) {
            System.err.println("Errore " + e.getMessage());
        }

        return list;
    }

    // registrazione
    public static void registerUser(long telegramId, String username, String firstName) {
        String sql = "INSERT OR IGNORE INTO users(telegram_id, username, first_name) VALUES(?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, String.valueOf(telegramId));
            ps.setString(2, username);
            ps.setString(3, firstName);
            ps.execute();
        } catch (Exception e) {
            System.err.println("⚠️ Errore registrazione utente: " + e.getMessage());
        }
    }

    //  salva carta
    public static void saveCardSearch(String cardName, long telegramId) {
        String sql = "INSERT INTO searched_cards(card, telegram_id) VALUES(?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cardName);
            ps.setString(2, String.valueOf(telegramId));
            ps.execute();
        } catch (Exception e) {
            System.err.println("⚠️ Errore salvataggio ricerca: " + e.getMessage());
        }
    }

    // salva tipo
    public static void saveTypeSearch(String type, long telegramId) {
        String sql = "INSERT INTO type_searches(type, telegram_id) VALUES(?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, type);
            ps.setString(2, String.valueOf(telegramId));
            ps.execute();
        } catch (Exception e) {
            System.err.println("⚠️ Errore salvataggio tipo: " + e.getMessage());
        }
    }
}