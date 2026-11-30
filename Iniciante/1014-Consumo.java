/*
* Beecrowd 1014 - Consumo.
* https://judge.beecrowd.com/pt/problems/view/1014
* Descrição: Calcule o consumo médio de um automóvel sendo fornecidos a distância total percorrida
(em Km) e o total de combustível gasto (em litros).
*/  

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        int km = sc.nextInt();
        double l = sc.nextDouble();
        
        double resultado = (km / l);
        
        System.out.printf("%.3f km/l%n", resultado);
        
        sc.close();
 
    }
 
}
