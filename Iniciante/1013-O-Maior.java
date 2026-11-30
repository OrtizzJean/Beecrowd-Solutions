/*
* Beecrowd 1013 - O Maior.
* https://judge.beecrowd.com/pt/problems/view/1013
* Faça um programa que leia três valores e apresente o maior dos três valores lidos seguido da mensagem “eh o maior”.
* Utilize a fórmula: MaiorAB = (a + b + |a - b|) / 2
* Obs.: a fórmula apenas calcula o maior entre os dois primeiros (a e b).
* Um segundo passo, portanto é necessário para chegar no resultado esperado.
*/  

import java.io.IOException;
import java.util.Scanner;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        //Passo 1: encontrar o maior entre a e b.
        int maiorAB = (a + b + Math.abs(a - b)) / 2;
        
        //Passo 2: encontrar o maior entre o resultado anterio e c.
        int maiorABC = (maiorAB + c + Math.abs(maiorAB - c)) / 2;
        
        System.out.println(maiorABC + " eh o maior");
        
        sc.close();
        
 
    }
 
}
