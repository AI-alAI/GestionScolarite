package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import exception.PersistanceException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://127.0.0.1:3306/gestion_scolarite?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws PersistanceException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new PersistanceException(
                "Driver MySQL introuvable : ajoutez mysql-connector-j.jar dans le Build Path", e);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new PersistanceException(
                "Erreur de connexion MySQL : " + e.getMessage(), e);
        }
    }
}