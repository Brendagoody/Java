package exerciciocondicionais;

//IF ELSE -------------------------------------------------------------------

public class ExercicioCondicionais {

    public static void main(String[] args) {
        
        int temp = 220;
        
        if(temp >= 150 && temp <= 270){
            System.out.println("O forno pode ser usado.");
        }
        
        else if(temp <= 150){
            System.out.println("O forno está abaixo da temperatura mínima");
        }
        
        else{
            System.out.println("O forno está acima da temperatura máxima");
        }
        
        // SWITCH CASE ------------------------------------------------------
       
                
                int opcao = 2;
        
        switch(opcao){
        
            case 1: 
                System.out.println("Opção 1 selecionada.");
                break;
                
            case 2:
                System.out.println("Opção 2 selecionada.");
                break;
                
            case 3: 
                System.out.println("Opção 3 selecionada.");
                break;
                
            default:
                System.out.println("Opção inválida");
                break;
        }
        
        
    }
}
