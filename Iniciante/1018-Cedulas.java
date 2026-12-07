/*
* Beecrowd 1018 - Cedulas.
* https://judge.beecrowd.com/pt/problems/view/1018
* Descrição: Leia um valor inteiro. A seguir, calcule
o menor número de notas possíveis (cédulas) no qual o
valor pode ser decomposto. As notas consideradas são de
100, 50, 20, 10, 5, 2 e 1. A seguir mostre o valor lido e a relação de notas necessárias.
*/  

import java.io.IOException;
import java.util.Scanner;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        System.out.println(n);
        
        int[] notas = {100, 50, 20, 10, 5, 2, 1};
        int resto = n;
        
        for(int nota : notas){
            int qtd = resto / nota;
            System.out.println(qtd + " nota(s) de R$ " + nota + ",00");
            resto %= nota;
        }
       sc.close();
 
    }
 
}
