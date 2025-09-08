package Db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:sqlite:veterinario.db";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
    
    public static void initializeDatabase() {
        try (Connection conn = getConnection()) {
            String createTable = """
                CREATE TABLE IF NOT EXISTS Veterinario (
                    id_veterinario INTEGER PRIMARY KEY,
                    id_usuario INTEGER,
                    crmv TEXT,
                    especialidade TEXT,
                    salario REAL
                )
                """;
            conn.createStatement().execute(createTable);
            
            // Insert sample data if table is empty
            String checkData = "SELECT COUNT(*) FROM Veterinario";
            var rs = conn.createStatement().executeQuery(checkData);
            if (rs.next() && rs.getInt(1) == 0) {
                String insertSample = """
                    INSERT INTO Veterinario (id_veterinario, id_usuario, crmv, especialidade, salario) 
                    VALUES 
                    (1, 101, 'CRMV-SP 12345', 'Cirurgia', 5500.00),
                    (2, 102, 'CRMV-RJ 67890', 'Dermatologia', 4800.00),
                    (3, 103, 'CRMV-MG 11111', 'Cardiologia', 6200.00)
                    """;
                conn.createStatement().execute(insertSample);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}