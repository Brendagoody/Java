
package projetojava;
import java.sql.*;
import java.util.Scanner;

public class Apagar {
    
    Conexao Conexao = new Conexao();
    Connection con = Conexao.Conectar();
    
    public void Apagar(){
    
        //Scanner objeto - armazena informações deletadas
    Scanner scan = new Scanner(System.in);
    
try {
    System.out.println("Digite o ID da jóia que será deletada");
    String aEscolhida = scan.nextLine();
    
    String Excluir = "DELETE FROM atelie_uniflora WHERE ID = ?";
    
    PreparedStatement pst = con.prepareStatement (Excluir);
    pst.setString(1, aEscolhida);
    pst.executeUpdate();
    
    System.out.println("Jóia excluída com sucesso!");
}//try

catch(SQLException e){

    System.out.println("Erro ao excluir jóia");
    
}//catch
}//void Apagar
}//class Apagar


