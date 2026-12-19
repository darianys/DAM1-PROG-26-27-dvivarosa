package ud3.practica;

import java.util.Arrays;
import java.util.Scanner;

public class Sueldos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir sueldo:");
        int sueldo = sc.nextInt();
        int cont = 1;
        int[] sueldos = new int[1];
        int suma = 0;
        int contE = 0;
        int contD = 0;

        while (sueldo != -1) {
            for (int i = 0; i < cont; i++) {
                if (sueldo == -1) {
                    break;
                } else {
                    cont++;
                    suma += sueldo;
                    sueldos[i] = sueldo;
                    sueldos = Arrays.copyOf(sueldos, cont);
                }
                sueldo = sc.nextInt();
            }
        }
        sc.close();

        Arrays.sort(sueldos);
        System.out.println("Sueldos: " + Arrays.toString(sueldos));
        System.out.println("Sueldo máximo: " + sueldos[sueldos.length - 1]);
        System.out.println("Sueldo mínimo: " + sueldos[1]);

        double media = (double) suma / cont;
        System.out.println("Media de los sueldos: " + media);
        for (int i = 0; i < sueldos.length; i++) {
            if (sueldos[i] > media)
                contE++;
            else
                contD++;
        }
        System.out.println("Sueldos por encima de la media: " + contE);
        System.out.println("Sueldos por debajo de la media: " + contD);

    }
}
