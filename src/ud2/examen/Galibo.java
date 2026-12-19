package ud2.examen;

import java.util.Scanner;

public class Galibo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Número de tuneles: ");
        int tuneles = sc.nextInt();

        int altura = 0;
        int alturaVieja = 0;
        int alturaMax = 0;
        int alturaMaxVieja = 0;
        int alturaMaxTotal = 0;
        int alturaMaxVieja2 = 0;

        for (int i = 0; i < tuneles; i++) {
            System.out.println("Número de Carriles (máximo 5) del tunel " + (i + 1) + ": " );
            int carriles = sc.nextInt();
            for (int j = 0; j < carriles; j++) {
                System.out.println("Introducir la altura del carril " + (j + 1) + ": ");
                altura = sc.nextInt();

                if (altura >= alturaVieja) {
                    alturaMax = altura;
                }
                alturaVieja = altura;
            }
            if (tuneles > 1 && i > 0) {
                alturaMaxVieja = alturaMax;
                if (alturaMaxVieja >= alturaMaxVieja2) {
                    alturaMaxTotal = alturaMaxVieja2;
                }
                alturaMaxVieja2 = alturaMax;
            } else {
                alturaMaxTotal = alturaMax;
            }
        }
        sc.close();

        System.out.println(alturaMaxTotal);
    }
}
