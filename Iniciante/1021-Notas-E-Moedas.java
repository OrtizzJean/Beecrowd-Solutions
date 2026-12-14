/*
* Beecrowd 1021 - Notas e Moedas.
* https://judge.beecrowd.com/pt/problems/view/1021
* Descrição: Leia um valor de ponto flutuante com
  duas casas decimais. Este valor representa um valor
  monetário. A seguir, calcule o menor número de notas
  e moedas possíveis no qual o valor pode ser decomposto.
  As notas consideradas são de 100, 50, 20, 10, 5, 2.
  As moedas possíveis são de 1, 0.50, 0.25, 0.10, 0.05 e 0.01.
  A seguir mostre a relação de notas necessárias.
*/  

import java.io.IOException;
import java.util.Scanner;
import java.util.Locale;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        double valor = sc.nextDouble();
        int centavos = (int) Math.round(valor * 100);
        
        int[] notas = {10000, 5000, 2000, 1000, 500, 200};
        int[] moedas = {100, 50, 25, 10, 5, 1};
        
        System.out.println("NOTAS:");
        for (int nota : notas){
            int qtd = centavos / nota;
            centavos %= nota;
            System.out.printf("%d nota(s) de R$ %.2f%n", qtd, nota / 100.0);
        }
        System.out.println("MOEDAS:");
        for (int moeda : moedas){
            int qtd = centavos / moeda;
            centavos %= moeda;
        System.out.printf("%d moeda(s) de R$ %.2f%n", qtd, moeda / 100.0);
        }
    sc.close();        
    }
    
}
