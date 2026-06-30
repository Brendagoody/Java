package exerciciotrycatch;

public class ExercicioTryCatch {

    public static void main(String[] args) {
      String bichos[] = {"Gato", "Tigre", "Pantera"};
      
      try{
          System.out.println(bichos[9]);}
      catch(Exception e){
          System.out.println("O índice não existe!" + e);
      }
    }
}
