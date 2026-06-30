package exemploserializacao;
import java.io.Serializable;

//essa classe vai ser implementada pela classe Serializable
public class Cliente implements Serializable {
    
    String nome;
    int idade;
    int telefone;
    transient int senha;
    //transient é para NÃO salvar a senha, pois é um dado sigiloso
    
    
}
