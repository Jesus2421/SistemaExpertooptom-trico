package sistemaexperto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conectar {
    private Connection C;
    private final String host = System.getenv().getOrDefault("DB_HOST", "localhost");
    private final String port =System.getenv().getOrDefault("DB_PORT", "3306");
    private final String database = System.getenv().getOrDefault("DB_NAME", "root");
    private final String user = System.getenv().getOrDefault("DB_USER", "");
    private final String password = System.getenv().getOrDefault("DB_PASSWORD", "");
    private final String url = "jdbc:mysql://" + host + ":" + port + "/" + database;
    public Conectar() {
        C = null;
        try{
            C = DriverManager.getConnection(url,user,password);
            System.out.print("Conexion establecida...");
        } catch (SQLException e){
            System.out.print("Conexion Fallida:" + e);
        }
    }
    public Connection getConnection(){
        return C;
    }
    public void desconectar(){
        try{
            if (C != null){
                C.close();
                System.out.print("se ha desconectado");
            }
        } catch (SQLException e){
            System.out.print("Error al cerrar la conexion:" + e);
        }
    }
}
    
