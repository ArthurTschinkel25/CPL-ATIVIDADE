package Atividade01;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Questao1 extends BaseExemplo {
    public void executar(){
        //Texto que será análisado por uma expressão regular
        String texto = "12345";

        // Expressão regular que válida apenas números inteiros positivos
        String regex = "^[0-9]+$";

        // Compila a expressão regular e a transforma em um padrão autômato
        Pattern pattern = Pattern.compile(regex);
        
        //Utiliza a classe Matcher para aplicar o autômato no texto, armazenando o endereço do pattern (regex que escreveu) e do texto passado para ele.
        Matcher matcher = pattern.matcher(texto);

        System.out.println("A string análisada é: " + texto);

        // O método matches percorre a string que foi passada como parâmetro e retorna true ou false se bater com o regex ou não.
        if(matcher.matches()){
            System.out.println("Válido!!! A string contém apenas números inteiros positivos");
        }
        else{
            System.out.println("Inválido !!! A string não contém apenas números inteiros positivos");
        }
    }
}
