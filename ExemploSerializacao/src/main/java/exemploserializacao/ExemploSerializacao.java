package exemploserializacao;
import java.util.Scanner;
import java.io.*;

public class ExemploSerializacao {

    public static void main(String[] args) throws Exception {
        
        //criando objetos
        Scanner scan = new Scanner(System.in);
        Cliente clt = new Cliente();
        
        //nextLine para texto 
        //nextInt para números
        System.out.println("Nome: ");
        clt.nome = scan.nextLine();
       
        System.out.println("Idade: ");
        clt.idade = scan.nextInt();
        
        System.out.println("Telefone (somente números)");
        clt.telefone = scan.nextInt();
        
        System.out.println("Senha: ");
        clt.senha = scan.nextInt();
        
   //SERIALIZANDO O OBJETO 
        
   //Salva o objeto em formato binário (fluxo de bytes)
   FileOutputStream arquivo = new FileOutputStream("Serializacao.bin");
   ObjectOutputStream gravar = new ObjectOutputStream(arquivo);
   gravar.writeObject(clt); //gravar todo o objeto clt (cliente)
   gravar.close(); //fechar
   System.out.println("Gravado com sucesso !");
    
    
   //DESSERIALIZANDO O OBJETO
   FileInputStream abrir = new FileInputStream("Serializacao.bin");
   ObjectInputStream lerArquivo = new ObjectInputStream (abrir);
   clt = (Cliente) lerArquivo.readObject();
   lerArquivo.close(); //o que fecha NÃO é o ue cria (abrir) e sim aquele que lê (lerArquivo)

        System.out.println("\n\n ~~DESSERIALIZAÇÃO~~");
        System.out.println("Nome: " +clt.nome);
        System.out.println("Idade: " +clt.idade);
        System.out.println("Telefone: " +clt.telefone);
        System.out.println("Senha: " +clt.senha);
}
}