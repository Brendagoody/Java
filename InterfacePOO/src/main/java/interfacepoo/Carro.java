
package interfacepoo;

public class Carro implements Veiculo {
    
    @Override
    public void ligar(){
        System.out.println("Ligando o carro..."); 
    }
    
    
    
    @Override
    public void parar(){
        System.out.println("Parando o carro..."); 
    }
}
