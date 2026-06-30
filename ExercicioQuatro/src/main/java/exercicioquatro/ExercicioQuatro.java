package exercicioquatro;

public class ExercicioQuatro {

    public static void main(String[] args) {
       
        int pizza = 3; //essa é a opção escolhida pelo cliente
        
        switch(pizza){ 
        
            case 1: 
                System.out.println("Pizza de Limão Siciliano");
                break;
                
            case 2:
                System.out.println("Pizza Romana");
                break;
                
            case 3: 
                System.out.println("Pizza de Alcachofra");
                break;
                
                case 4: 
                System.out.println("Calzone 5 Queijos");
                break;
                
            default:
                System.out.println("Opção Inválida");
                break;
         }
    }
}
