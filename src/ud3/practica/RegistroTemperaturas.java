package ud3.practica;

import java.util.Arrays;
import java.util.Scanner;

public class RegistroTemperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temperaturas = new double[0];
        double suma = 0;
        double media = 0;
        int dia = 0; 
        System.out.println("Introducir temperatura: ");
        double temp = sc.nextDouble();

        while (temp != -999) {
            temperaturas = Arrays.copyOf(temperaturas, temperaturas.length + 1);
            temperaturas[temperaturas.length - 1] = temp;

            System.out.println("Introducir temperatura: ");
            temp = sc.nextDouble();
        }
        sc.close();

        Arrays.sort(temperaturas);
        System.out.println("La temperaturas son: " + Arrays.toString(temperaturas));
        System.out.println("Temperatura mínima: " + temperaturas[0]);
        System.out.println("Temperatura máxima: " + temperaturas[temperaturas.length - 1]);

        for (int i = 0; i < temperaturas.length; i++) {
            suma += temperaturas[i];
            media = suma / temperaturas.length;
            if (i == temperaturas.length - 1 && temperaturas[i] > media) {
                    dia ++;
            }
        }
        System.out.println("La media de la temperatura es: " + media);
        System.out.println("Días con temperatura mayor a la media: " + dia);
    }
}
