package exercicioumapi;
import java.util.Scanner;

public class ExercicioUmAPI {

    public static void main(String[] args) {
        
        // primeiro número capturado
        Scanner scan = new Scanner (System.in);
        System.out.println("Digite o primeiro número: ");
        double n1 = scan.nextDouble();

        // segundo número capturado
        System.out.println("Digite o segundo número: ");
        double n2 = scan.nextDouble();
        
        // limpeza memória para o string funcionar
        scan.nextLine();
        
        // escolha da operação
        System.out.println("Agora escolha qual operação deseja realizar: ");
       
        //variavel String vazia
       String opcao = null;
        
       // orientação para destinar o resultado do case
       System.out.println("A - soma");
       System.out.println("B - subtração");
       System.out.println("C - multiplicação");
       System.out.println("D - divisão");
       opcao = scan.nextLine();
       
        // variavel para a resposta
        double resp;
        
        //switch (trocar, mudar) tipo uma paleta de opções
        switch (opcao){
            
        
            case "A":  // opção 1 (A)                          
             resp = n1+n2; // variavel resp guardou a resposta
                System.out.println(resp); // exibição do resultado
            break;
            
            case "B": // opção 2 (B)
            resp = n1-n2; // variavel resp guardou a resposta
                System.out.println(resp); // exibição do resultado
            break;
            
            case "C": // opção 3 (C)
            resp = n1*n2; // variavel resp guardou a resposta
                System.out.println(resp); // exibição do resultado
            break;
            
            case "D": // opção 4 (D)
            resp = n1/n2; // variavel resp guardou a resposta
                System.out.println(resp); // exibição do resultado
            break;
            
            
            
            
            
            
        }
        
        
        
    }
}
