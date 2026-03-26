
package com.example.demo.config;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

@Component
public class TempTableInitializer {
    private final EntityManager entityManager;
    public TempTableInitializer(EntityManager entityManager) { this.entityManager = entityManager; }

    @PostConstruct
    public void init() {
        entityManager.unwrap(Session.class).doWork(connection -> {
            try (var stmt = connection.createStatement()) {
                stmt.execute("CREATE LOCAL TEMPORARY TABLE IF NOT EXISTS temp_data (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "name VARCHAR(255), value DOUBLE, data_date TIMESTAMP)");
                stmt.execute("INSERT INTO temp_data (name, value, data_date) VALUES " +
                        "('A', 100.50, NOW())," +
                        "('B', 200.75, NOW() - INTERVAL '5' DAY)," +
                        "('C', 300.25, NOW() - INTERVAL '40' DAY)");
            }
        });
    }
}
