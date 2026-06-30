
package projetojava; //meu projeto
import java.sql.*; //bd
import java.time.LocalDate; //data
import java.time.LocalTime; //hora
import java.time.format.DateTimeFormatter; //formato
import java.util.Scanner; //entrada de dados
import java.time.*; //universal

public class Alterar {
    
    Conexao Conexao = new Conexao();
    Connection con = Conexao.Conectar();
    
public void Alterar(){ 
    
    Scanner scan1 = new Scanner (System.in);
    Scanner scan2 = new Scanner (System.in);
    
    Scanner scan3 = new Scanner (System.in);
    Scanner scan4 = new Scanner (System.in);
    
    Scanner scan5 = new Scanner (System.in);
    Scanner scan6 = new Scanner (System.in);
    
    Scanner scan7 = new Scanner (System.in);
    Scanner scan8 = new Scanner (System.in);
    
    
    Scanner scan = new Scanner(System.in);
    
  int opcao = 0; //void
        
        while(opcao !=5){ //entao tem 5 opcoes, além dessas 5 dará errado
            System.out.println(" Alteração \n");
            System.out.println("1 - Gema");
            System.out.println("2 - Produto");
            System.out.println("3 - Material");
            System.out.println("4 - Peso");
            System.out.println("5 - Valor");
            opcao = scan.nextInt();
            
switch(opcao){ 
    
case 1:        
try {
    System.out.println("Código (ID) do produto que deseja alterar");
    int ID = scan1.nextInt();
    System.out.println("Para qual gema pretende alterar ?");
    String Gema = scan2.nextLine();
    
    String Sub = "UPDATE atelie_uniflora SET Gema = ? WHERE ID = ?";
    
    //função Prepared - Método Prepare
    PreparedStatement pst = con.prepareStatement (Sub);
        pst.setInt (1, ID);
        pst.setString (2, Gema);
        pst.executeUpdate();
        
        System.out.println("Jóia alterada com sucesso !");
        
         LocalDate Data = LocalDate.now();
        DateTimeFormatter barra = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Data da alteração: " +Data.format(barra));
      
        LocalTime Hora = LocalTime.now();
        System.out.println("Hora da alteração: " +Hora);
}//try  
catch (SQLException e){
    System.out.println("Erro ao alterar jóia");
}//catch
  break;
               

case 2:
try {
    System.out.println("Código (ID) do produto que deseja alterar");
    int ID = scan3.nextInt();
    System.out.println("Para qual categoria pretende alterar ?");
    String Produto = scan4.nextLine();
    
    String Sub = "UPDATE atelie_uniflora SET Produto = ? WHERE ID = ?";
    
    //função Prepared - Método Prepare
    PreparedStatement pst = con.prepareStatement (Sub);
        pst.setInt (1, ID);
        pst.setString (2, Produto);
        pst.executeUpdate();
        
        System.out.println("Jóia alterada com sucesso !");
        
        LocalDate Data = LocalDate.now();
        DateTimeFormatter barra = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Data da alteração: " +Data.format(barra));
      
        LocalTime Hora = LocalTime.now();
        System.out.println("Hora da alteração: " +Hora);
}//try  
catch (SQLException e){
    System.out.println("Erro ao alterar jóia");
}//catch
break;


case 3:
try {
    System.out.println("Código (ID) do produto que deseja alterar");
    int ID = scan5.nextInt();
    System.out.println("Para qual material pretende alterar ?");
    String Material = scan6.nextLine();
    
    String Sub = "UPDATE atelie_uniflora SET Material = ? WHERE ID = ?";
    
    //função Prepared - Método Prepare
    PreparedStatement pst = con.prepareStatement (Sub);
        pst.setInt (1, ID);
        pst.setString (2, Material);
        pst.executeUpdate();
        
        System.out.println("Jóia alterada com sucesso !");
        
        LocalDate Data = LocalDate.now();
        DateTimeFormatter barra = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Data da alteração: " +Data.format(barra));
      
        LocalTime Hora = LocalTime.now();
        System.out.println("Hora da alteração: " +Hora);
}//try 
catch (SQLException e){
    System.out.println("Erro ao alterar jóia");
}//catch
break;


case 4:
try {
    System.out.println("Código (ID) do produto que deseja alterar");
    int ID = scan5.nextInt();
    System.out.println("Novo peso do produto");
    Double Peso = scan6.nextDouble();
    
    String Sub = "UPDATE atelie_uniflora SET Peso = ? WHERE ID = ?";
    
    //função Prepared - Método Prepare
    PreparedStatement pst = con.prepareStatement (Sub);
        pst.setInt (1, ID);
        pst.setDouble (2, Peso);
        pst.executeUpdate();
        
        System.out.println("Jóia alterada com sucesso !");
        
        LocalDate Data = LocalDate.now();
        DateTimeFormatter barra = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Data da alteração: " +Data.format(barra));
      
        LocalTime Hora = LocalTime.now();
        System.out.println("Hora da alteração: " +Hora);
        
}//try 
catch (SQLException e){
    System.out.println("Erro ao alterar jóia");
}//catch
break;


case 5:
try {
    System.out.println("Código (ID) do produto que deseja alterar");
    int ID = scan7.nextInt();
    System.out.println("Valor do produto");
    Double Valor = scan8.nextDouble();
    
    String Sub = "UPDATE atelie_uniflora SET Valor = ? WHERE ID = ?";
    
    //função Prepared - Método Prepare
    PreparedStatement pst = con.prepareStatement (Sub);
        pst.setInt (1, ID);
        pst.setDouble (2, Valor);
        pst.executeUpdate();
        
        System.out.println("Jóia alterada com sucesso !");
        
        LocalDate Data = LocalDate.now();
        DateTimeFormatter barra = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Data da alteração: " +Data.format(barra));
      
        LocalTime Hora = LocalTime.now();
        System.out.println("Hora da alteração: " +Hora);
}//try 
catch (SQLException e){
    System.out.println("Erro ao alterar jóia");
}//catch
break;
                       
}//switch
}//while
}//void Alterar
}//class Alterar
