package projetojava; //meu projeto
import java.sql.*; //bd
import java.util.Scanner; //entrada de dados
import java.time.LocalDate; //data
import java.time.LocalTime; //hora
import java.time.format.DateTimeFormatter; //formato
import java.time.*;

public class Novo { //essa é a classe
    
    Conexao Conexao = new Conexao();
    Connection con = Conexao.Conectar();
    
    public void Novo(){ //esse é o método
    
    Scanner scanPR = new Scanner (System.in); //onde vai guardar a info
    Scanner scanG = new Scanner (System.in);
    Scanner scanM = new Scanner (System.in); 
    Scanner scanP = new Scanner (System.in);
    Scanner scanV = new Scanner (System.in);
    
    try {
            System.out.println(">    Informações da jóia    <\n");
            
            System.out.println("Produto: ");
            String Produto = scanPR.nextLine();
    
            System.out.println("Gema: ");
            String Gema = scanG.nextLine();
            
            System.out.println("Material: ");
            String Material = scanM.nextLine();
            
            System.out.println("Peso: ");
            double Peso = scanP.nextDouble();
            
            System.out.println("Valor: ");
            double Valor = scanV.nextDouble();
            double Imposto = 32.80;
            System.out.println("Valor do produto com o imposto de importação: " + (Valor + Imposto));
            
            String add = "INSERT INTO atelie_uniflora (Produto, Gema, Material, Peso, Valor) VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement pst = con.prepareStatement(add);
            pst.setString (1, Produto);
            pst.setString (2, Gema);
            pst.setString (3, Material);
            pst.setDouble (4, Peso);
            pst.setDouble (5, Valor);
            pst.executeUpdate();
            System.out.println("Jóia cadastrada no sistema com sucesso!\n");
            
            LocalDate Data = LocalDate.now();
        DateTimeFormatter barra = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Data da criação: " +Data.format(barra));
      
        LocalTime Hora = LocalTime.now();
        System.out.println("Hora da criação: " +Hora);
             }//try
    
    catch(SQLException e){
        System.out.println("Erro ao cadastrar joia no sistema!\n");
       
}//catch
}//método void Novo
}//novo
