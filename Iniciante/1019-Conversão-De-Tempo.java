/*
* Beecrowd 1019 - Convrsão de Tempo.
* https://judge.beecrowd.com/pt/problems/view/1019
* Descrição: Leia um valor inteiro, que é o tempo 
  de duração em segundos de um determinado evento
  em uma fábrica, e informe-o expresso no formato
  horas:minutos:segundos.
*/  

import java.io.IOException;
import java.util.Scanner;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        
        int totalSegundos = sc.nextInt();
        
        int horas = totalSegundos / 3600;
        int resto = totalSegundos % 3600;
        
        int minutos = resto / 60;
        int segundos = resto % 60;
        
        System.out.println(horas + ":" + minutos + ":" + segundos);
        
        sc.close();
    }
 
}
