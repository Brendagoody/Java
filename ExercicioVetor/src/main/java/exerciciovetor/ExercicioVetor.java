package exerciciovetor;

public class ExercicioVetor {

    public static void main(String[] args) {
       
   
    
    // VETOR (ARRAY EM INGLÊS ---------------------------------------
    
    String vetor [] = {"Brenda", "Bianca", "Beatriz", "Betânia"};
            System.out.println("Vetor");
            System.out.println("Posição 0: " + vetor [0]);
            System.out.println("Posição 1: " + vetor [1]);
            System.out.println("Posição 2: " + vetor [2]);
            System.out.println("Posição 3: " + vetor [3]);
    
    // MATRIZ -------------------------------------------------------
    
    int matriz [][] = {{2, 20, 200}, {4, 40, 400} , {6, 60, 600} };
        System.out.println("\nMatriz");
        for(int i = 0; i <matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                System.out.print(matriz [i] [j] + " ");
            }
            System.out.println("");
        }
    }

  }   

