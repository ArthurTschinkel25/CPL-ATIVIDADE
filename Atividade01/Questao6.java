package Atividade01;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Questao6 extends BaseExemplo{
    public void executar(){
        //Texto que será análisado por uma expressão regular
        String texto = "25/10/2024";

        // Expressão regular que válida apenas data válidas no formato dd/mm/aaaa
        String regex = "^[0-9]{2}/[0-9]{2}/[0-9]{4}$";

        // Compila a expressão regular e a transforma em um padrão autômato
        Pattern pattern = Pattern.compile(regex);

        //Utiliza a classe Matcher para aplicar o autômato no texto, armazenando o endereço do pattern (regex que escreveu) e do texto passado para ele.
        Matcher matcher = pattern.matcher(texto);

        System.out.println("A string análisada é: " + texto);

        // Antes de fazer toda a lógica de separação para mostrar separamente dia, mês e ano, verifica se o texto é válido de acordo com a expressão regular
        if(matcher.matches())
        {
            // Separa o texto através do caracter "/" em um array de strings
            String[] partes = texto.split("/");
            // Itera sobre todos elementos do array de strings e os mostra separadamente
            for(String parte : partes)
            {
                System.out.println(parte);
            }
        }
    }
}