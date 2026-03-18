package Atividade01;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Questao8 extends BaseExemplo {
    public void executar() {
        //Texto que será análisado por uma expressão regular
        String texto = "(67) 99876-1234";

        // Grupo 1-> O ddd e o primeiro '9'
        // Grupo 2-> Os 4 números que vamos esconder
        // Grupo 3 ->  Hífen + 4 números finais
        String regex = "^(\\(\\[0-9]{2}\\)\\s9)(\\[0-9]{4})(-\\[0-9]{4})$";

        // Compila a expressão regular e a transforma em um padrão autômato
        Pattern pattern = Pattern.compile(regex);

        //Utiliza a classe Matcher para aplicar o autômato no texto, armazenando o endereço do pattern (regex que escreveu) e do texto passado para ele.
        Matcher matcher = pattern.matcher(texto);

        // Substituímos mantendo a gaveta 1 e a 3, e trocando a 2 por asteriscos
        String textoMascarado = matcher.replaceAll("$1****$3");

        //Exibe telefone inicial
        System.out.println("Telefone original: " + texto);

        //Exibe telefone mascarado
        System.out.println("Telefone mascarado: " + textoMascarado);
    }
}