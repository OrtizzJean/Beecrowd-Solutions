/*
* Beecrowd 1015 - Distancia entre dois pontos.
* https://judge.beecrowd.com/pt/problems/view/1015
* Descrição: Leia os quatro valores correspondentes aos eixos x e y de dois pontos quaisquer no plano,
p1(x1,y1) e p2(x2,y2) e calcule a distância entre eles, mostrando 4 casas decimais, segundo a fórmula:

*/  

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
 

public class Main {
 
    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        
        double dx = x2 - x1;
        double dy = y2 - y1;
        
        double distancia = Math.sqrt((dx * dx) + (dy * dy));
        
        System.out.printf("%.4f%n", distancia);
        
        sc.close();
        
 
    }
 
}
