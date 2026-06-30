
package projetojava;
import java.sql.*;
import java.util.Scanner;


public class Visualizar {
    
    Scanner scan = new Scanner(System.in);
    Conexao Conexao = new Conexao();
    Connection con = Conexao.Conectar();
    
    public void Visualizar(){
   
    
    
try {
    
   String ver = "SELECT * FROM atelie_uniflora"; //ver
   Statement stm = con.createStatement(); //criar declaração
   ResultSet Res = stm.executeQuery(ver); // para ver
  
           
while (Res.next()){ 
    System.out.println("\n" + "ID: " +Res.getInt("ID"));
    System.out.println("Produto: " +Res.getString("Produto"));
    System.out.println("Gema: " +Res.getString("Gema"));
    System.out.println("Material: " +Res.getString("Material"));
    System.out.println("Peso: " +Res.getDouble("Peso"));
    System.out.println("Valor: " +Res.getDouble("Valor"));
    

}//while
}//try   
catch(SQLException e){
    System.out.println("Erro ao visualizar joia cadastrada \n");
}//catch    
}//void Visualizar    
}//método void Visualizar
