package Atividade01;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Questao5 extends BaseExemplo {
        public void executar(){
        //Texto que será análisado por uma expressão regular
        String texto = "Maria tem 23 anos e comprou 5 livros por 120 reais.";

        //EXPRESSAO REGULAR QUE ACEITA APENAS NUMEROS COM 2 OU MAIS DIGITOS
        String regex = "[0-9]{2,}";

        // Compila a expressão regular e a transforma em um padrão autômato
        Pattern pattern = Pattern.compile(regex);
        
        //Utiliza a classe Matcher para aplicar o autômato no texto, armazenando o endereço do pattern (regex que escreveu) e do texto passado para ele.
        Matcher matcher = pattern.matcher(texto);

        System.out.println("A string análisada é: " + texto);

        // O método find percorre a string e retorna true sempre que encontrar um trecho correspondente com o regex (deixando esse trecho "marcado")
        while(matcher.find())
        {
            // O método group retorna o trecho da string que está coerente com as regras regex definidas (o trecho marcado pelo find)
            System.out.println(matcher.group());
        }
    }   
}
