package Atividade01;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Questao7 extends BaseExemplo{
    public void executar(){
        String texto = "123.456.789-00";

        // Expressão regular que válida apenas CPFS, os parênteses são necessários para separar em grupos cada trecho que será analisado
        String regex = "^([0-9]{3})\\.([0-9]{3})\\.([0-9]{3})-([0-9]{2})$";

        // Compila a expressão regular e a transforma em um padrão autômato
        Pattern pattern = Pattern.compile(regex);

        //Utiliza a classe Matcher para aplicar o autômato no texto, armazenando o endereço do pattern (regex que escreveu) e do texto passado para ele.
        Matcher matcher = pattern.matcher(texto);

        //Exibe o texto original
        System.out.println("Texto original: " + texto);     

        //Utiliza replaceAll para substituir os primeiros 9 digitos do CPF por asterisco, os últimos 2 continuam iguais por conta do $4
        // Porque aplicar a máscara no objeto Matcher ao invés de diretamente na string texto? 
        //Caso tenham 1000 CPFS, aplicando na string o mesmo regex seria compilado 1000 vezes, o matcher compila um molde apenas uma vez que sera reutilizado. 
        //$4 pega os últimos 2 números do CPF corretamente pois eles represetam o quarto grupo (por isso a expressão regular está separada entre parênteses)
        String textoMascarado =  matcher.replaceAll( "***.***.***-$4");

        //Exibe o texto mascarado
        System.out.println("Texto mascarado: " + textoMascarado);
    }
}
