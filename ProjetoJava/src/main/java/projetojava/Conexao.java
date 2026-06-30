package projetojava;
import java.sql.*;

public class Conexao {
    
    public Connection Conectar(){
        Connection con = null;
        
        try {
            String url = "jdbc:mysql://localhost:3306/java2026_web1?user=root&password=";
            con = DriverManager.getConnection(url);
            System.out.println("Conectado com sucesso!\n");
        } catch(SQLException e){
            System.out.println("Erro de conexão!\n");
        }
        return con;
    }
}