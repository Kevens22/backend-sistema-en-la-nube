package com.eapiis.main;

import java.sql.SQLException;

import javax.sql.DataSource;

import org.mariadb.jdbc.MariaDbPoolDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MariaDbConfig {

    @Bean
    public DataSource dataSource() {
        MariaDbPoolDataSource dataSource = null;
        try {
            dataSource = new MariaDbPoolDataSource();
            dataSource.setUrl("jdbc:mariadb://localhost:3308/dbinventario");
            dataSource.setUser("root");
            dataSource.setPassword("321"); // sin contraseña
            System.out.println("✅ Conexión exitosa a MariaDB");
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar a MariaDB: " + e.getMessage());
        }

        return dataSource;
    }
}
