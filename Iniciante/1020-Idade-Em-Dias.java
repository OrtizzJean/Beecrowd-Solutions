/*
* Beecrowd 1020 - Idade em dias.
* https://judge.beecrowd.com/pt/problems/view/1020
* Descrição: Leia um valor inteiro correspondente à idade de uma pessoa em dias e informe-a em anos, meses e dias
  Obs.: apenas para facilitar o cálculo, considere todo ano com 365 dias e todo mês com 30 dias. Nos casos de teste
  nunca haverá uma situação que permite 12 meses e alguns dias, como 360, 363 ou 364. Este é apenas um exercício
  com objetivo de testar raciocínio matemático simples.
*/  

import java.io.IOException;
import java.util.Scanner;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        
        int dias = sc.nextInt();
        
        int calendarios[] = {365, 30, 1};
        String[] textos = {" ano(s)", " mes(es)", " dia(s)"};
        int i = 0;
        
        for (int calendario : calendarios){
            int qtd = dias / calendario;
            dias %= calendario; // atualiza 'dias' com o resto
            
            System.out.println(qtd + textos[i]);
            i++;
        }
        sc.close();
     }
}
