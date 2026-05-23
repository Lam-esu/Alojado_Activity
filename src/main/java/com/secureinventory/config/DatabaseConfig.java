package com.secureinventory.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public final class DatabaseConfig {
    private static HikariDataSource dataSource;

    private DatabaseConfig() {}

    public static synchronized DataSource getDataSource() {
        if (dataSource == null) {
            String host = AppConfig.get("DB_HOST");
            String port = AppConfig.get("DB_PORT");
            String dbName = AppConfig.get("DB_NAME");
            String user = AppConfig.get("DB_USER");
            String password = AppConfig.get("DB_PASSWORD");

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl("jdbc:mysql://" + host + ":" + port + "/" + dbName +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
            config.setUsername(user);
            config.setPassword(password);
            config.setMaximumPoolSize(10);
            config.setMinimumIdle(2);
            config.setConnectionTimeout(30000);
            config.setIdleTimeout(600000);
            config.setMaxLifetime(1800000);

            dataSource = new HikariDataSource(config);
        }
        return dataSource;
    }

    public static synchronized void closeDataSource() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
