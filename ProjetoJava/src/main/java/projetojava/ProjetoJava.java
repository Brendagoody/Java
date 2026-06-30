package projetojava; //meu projeto
import java.sql.*; //bd
import java.util.Scanner; //interatividade

public class ProjetoJava {

    Conexao Conexao = new Conexao(); //classe para Conexao com bd
    Connection con = Conexao.Conectar(); //objeto Conexao "con"
    
    public static void main(String[] args) {
    
        Scanner scan = new Scanner(System.in); //criando variavel para o scanner
        Novo Novo = new Novo();
        Visualizar Visualizar = new Visualizar();
        Alterar Alterar = new Alterar();
        Apagar Apagar = new Apagar();
        
        int opcao = 0; //void
        
        while(opcao != 5){ //entao tem 5 opcoes, além dessas 5 dará errado
            System.out.println("\n MENU > CONFIGURAÇÕES \n");
            System.out.println("1 - Criar nova joia");
            System.out.println("2 - Visualizar a coleção");
            System.out.println("3 - Alterar joia");
            System.out.println("4 - Apagar joia do sistema");
            System.out.println("5 - Sair do Sistema \n");
            opcao = scan.nextInt(); //para limpar "cachê" e "redigitar"
            
            switch(opcao){ //"tabela de opções"
                
                case 1: //opcao 1
                    Novo.Novo();
                    break;
                    
                case 2: //opcao 2
                    Visualizar.Visualizar();
                    break;
                    
                case 3://opcao 3
                    Alterar.Alterar();
                    break;
                    
                case 4: //opcao 4
                    Apagar.Apagar();
                    break;
                    
                case 5: //opcao 5 de sair do menu
                    System.exit(0);
                    break;
                    
                default: //mensagem de erro
                    System.out.println("Opção Inválida!");
                    break;
                    
            }//switch
        }//while
    }//main
    
}//ProjetoJava
