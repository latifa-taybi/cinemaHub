package org.cinemaHub;

import org.cinemaHub.config.PersistenceConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.sql.DataSource;
import java.sql.Connection;

public class App {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(PersistenceConfig.class)) {

            DataSource dataSource = context.getBean(DataSource.class);
            try (Connection connection = dataSource.getConnection()) {
                if (connection != null) {
                    System.out.println("✅ Connexion à la base de données réussie !");
                } else {
                    System.out.println("❌ Échec de la connexion à la base de données.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
