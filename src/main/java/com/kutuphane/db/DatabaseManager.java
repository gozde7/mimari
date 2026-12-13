package com.kutuphane.db;

import com.kutuphane.exception.DataAccessException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.function.Supplier;

/**
 * SINGLETON deseni: Uygulama boyunca tek bir veritabanı bağlantısını yöneten sınıf.
 * Veritabanı, çalışma dizininde "kutuphane.db" dosyası olarak saklanır.
 */
public final class DatabaseManager {

    private static final String DB_FILE = "kutuphane.db";
    private static DatabaseManager instance;

    private final Connection connection;

    private DatabaseManager() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:" + DB_FILE);
            try (Statement st = connection.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            }
            createSchema();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DataAccessException(e);
        }
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public String getDatabasePath() {
        return new java.io.File(DB_FILE).getAbsolutePath();
    }

    private void createSchema() {
        try (InputStream in = DatabaseManager.class.getResourceAsStream("/schema.sql")) {
            if (in == null) {
                throw new IllegalStateException("schema.sql bulunamadı.");
            }
            String script = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            StringBuilder clean = new StringBuilder();
            for (String line : script.split("\n")) {
                if (!line.trim().startsWith("--")) {
                    clean.append(line).append('\n');
                }
            }
            try (Statement st = connection.createStatement()) {
                for (String sql : clean.toString().split(";")) {
                    if (!sql.trim().isEmpty()) {
                        st.execute(sql);
                    }
                }
            }
        } catch (IOException | SQLException e) {
            throw new DataAccessException(e);
        }
    }

    /** Verilen işlemi tek bir transaction içinde çalıştırır; hata olursa geri alır. */
    public synchronized <T> T transaction(Supplier<T> action) {
        try {
            if (!connection.getAutoCommit()) {
                return action.get(); // zaten bir transaction içindeyiz
            }
            connection.setAutoCommit(false);
            try {
                T result = action.get();
                connection.commit();
                return result;
            } catch (RuntimeException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    public void runInTransaction(Runnable action) {
        transaction(() -> {
            action.run();
            return null;
        });
    }
}
