package exerciciostreamapi;

import java.util.*;
import java.util.stream.Collectors;

public class Exercicio {
    public static void main(String[] args)  {
        String[] posicoes = {"Goleiro", "Defensor", "Meio-Campista", "Atacante"};
        String[] times = {"Flamengo", "São Paulo", "Palmeiras", "Santos", "Corinthians", "Grêmio", "Internacional", "Fluminense", "Atlético Mineiro", "Cruzeiro"};
        String[] nomes = {
                "Neymar", "Gabriel Barbosa", "Alisson", "Marquinhos", "Casemiro",
                "Roberto Firmino", "Thiago Silva", "Richarlison", "Lucas Paquetá", "Éder Militão",
                "Vinícius Júnior", "Fabinho", "Douglas Luiz", "Everton Ribeiro", "Ederson",
                "Gabriel Jesus", "Danilo", "Rodrygo", "Fred", "Reinier"
        };

        List<Jogador> jogadores = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            Random r = new Random();
            String posicao = posicoes[r.nextInt(posicoes.length)];
            String time = times[r.nextInt(times.length)];
            String nome = nomes[r.nextInt(nomes.length)];
            int idade = r.nextInt(18, 40);
            int gols = r.nextInt(0, 10);
            jogadores.add(
                    new Jogador(nome, posicao, idade, time, gols));
        }

        //Questão 01

        jogadores.stream()
                .map(j -> j.getNome())
                .forEach(System.out::println);

        //Questão 02

        System.out.println();

        jogadores.stream()
                .filter(j -> j.getTime().equals("Flamengo"))
                .map(g -> g.getNome())
                .forEach(System.out::println);

        //Questão 03

        jogadores.stream()
                .filter(j -> j.getTime().equals("Flamengo"))
                .filter(h -> h.getGolsMarcados() > 5)
                .map(g -> g.getNome())
                .forEach(System.out::println);

        //Questão 04

        System.out.println();

        Map<String, List<Jogador>> jogadoresPorTime = jogadores.stream()
                .collect(Collectors.groupingBy(Jogador::getTime));

        jogadoresPorTime.forEach((time, listaDeJogadores) -> {

            // Imprime o nome do time (a chave)
            System.out.println(  time );
            System.out.println();



            listaDeJogadores.forEach(jogador -> {
                System.out.println(  jogador.getNome() );
            });
            System.out.println();
        });

            //Questão 05

        System.out.println();

        jogadores.stream()
                .mapToInt(i -> i.getIdade())
                .average()
                .stream().forEach(System.out::println);

            //Questão 06

        System.out.println();

        jogadores.stream()
                .filter(j -> j.getTime().equals("Flamengo"))
                .mapToInt(i -> i.getIdade())
                .average()
                .stream().forEach(System.out::println);

            //Questão 07

        System.out.println();

        jogadores.stream()
                .max(Comparator.comparingInt(Jogador::getIdade))
                .map(j -> j.getNome())
                .stream()
                .forEach(System.out::println);

            //Questão 08

        System.out.println();

        jogadores.stream()
                .max(Comparator.comparingInt(Jogador::getIdade))
                .map(j -> j.getTime())
                .stream()
                .forEach(System.out::println);

            //Questão 09

        System.out.println();

        jogadores.stream()
                .min(Comparator.comparingInt(Jogador::getIdade))
                .map(j -> j.getNome())
                .stream()
                .forEach(System.out::println);

            //Questão 10

        System.out.println();

        jogadores.stream()
                .max(Comparator.comparingInt(Jogador::getGolsMarcados))
                .map(j -> j.getNome())
                .stream()
                .forEach(System.out::println);

            //Questão 11

        System.out.println();

        jogadores.stream()
                .max(Comparator.comparingInt(Jogador::getGolsMarcados))
                .map(j -> j.getTime())
                .stream()
                .forEach(System.out::println);

            //Questão 12

        System.out.println();

        int somatorio = jogadores.stream()
                .filter(i -> i.getTime().equals("Flamengo"))
                .mapToInt(j -> j.getGolsMarcados())
                .sum();
        System.out.println(somatorio);

            //Questão 13

        System.out.println();

        jogadores.stream()
                .map(j -> j.getNome())
                .sorted()
                .forEach(System.out::println);

            /*
            --------------------
            Parte 2 da atividade
            --------------------
             */






    }
}