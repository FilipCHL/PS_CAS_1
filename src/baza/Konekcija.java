/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author nikol
 */
public class Konekcija {
    private static Konekcija instance;
    private Connection connection;
    private Konekcija() {
        
        try {
            String url = "jdbc:mysql://localhost:3306/ps_sql_1";
            connection = DriverManager.getConnection(url, "root", "");
            connection.setAutoCommit(false);
        } catch (SQLException ex) {
            System.getLogger(Konekcija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public static Konekcija getInstace() {
        if(instance==null) {
            instance = new Konekcija();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
    
    
    
}
