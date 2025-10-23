
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {
    Connection con;
    public Connection getConnection()  
    {
        try {
            String myDB = "jdbc:mysql://localhost:3306/sistemaventa";
            con = DriverManager.getConnection(myDB, "root", "");
            return con;
        } catch(SQLException ex) {
            System.out.println(ex.toString());
        }
        return null;
    }
}
