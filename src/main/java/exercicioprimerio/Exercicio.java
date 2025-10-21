package exercicioprimerio;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class Exercicio {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5,6,7,8,10,25);
        List<String> palavras = Arrays.asList("pera","maçã","elefante","uva","arara", "assim");
        List<Pessoa> pessoas = Arrays.asList(
        new Pessoa("a",28),
        new Pessoa("b",35),
        new Pessoa("c",12),
                new Pessoa("d",12),
         new Pessoa("e",19));

        // Questão 01
        numeros.stream()
                .map(e -> e*e).forEach(System.out::println);

        //Questão02
        pessoas.stream()
                .filter(i -> i.idade > 18)
                .map(n -> n.nome)
                .forEach(System.out::println);

        //Questão 06
        System.out.println("Questão 06");

        palavras.stream()
                        .filter(n -> n.startsWith("a"))
                        .map(n -> n.toUpperCase())
                        .forEach(System.out::println);

        System.out.println();

        //Questão 08
    System.out.println("Questão 08");


        palavras.stream()
                .filter(p -> p.length() > 3)
                .map(m -> m.toUpperCase())
                .forEach(System.out::println);

        //Questão 09
        System.out.println();
        System.out.println("Questão 09");

        pessoas.stream()
                        .map(n -> n.nome)
                        .forEach(System.out::println);


        System.out.println();

        //Questão 10
        System.out.println("Questão 10");

        pessoas.stream()
                .filter(i -> i.idade < 30)
                .map(n -> n.nome)
                .forEach(System.out::println);

        //Questão 15
        System.out.println();
        System.out.println("Questão 15");
        numeros.stream()
                .filter(n -> n%2 == 0)
                .map(i -> i*2)
                .distinct()
                .sorted()
                .forEach(System.out::println);



    }
}
