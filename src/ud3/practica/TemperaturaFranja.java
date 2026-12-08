package ud3.practica;

import java.util.Arrays;

public class TemperaturaFranja {
    public static void main(String[] args) {
        double[][] temperaturas = {
                { 14.0, 18.5, 24.0, 16.0 },
                { 12.5, 20.0, 26.5, 17.5 },
                { 15.0, 19.5, 23.0, 15.5 },
                { 13.5, 18.0, 24.5, 15.0 }
        };
        System.out.println(mediaFranjaMasCalurosa(temperaturas));
    }

    static double mediaFranjaMasCalurosa(double[][] temperaturas) {
        double suma = 0;
        double[] media = new double[temperaturas.length];

        if (temperaturas == null || temperaturas.length == 0 || temperaturas[0] == null || temperaturas[0][0] == 0) {
            return -1;
        }

        for (int i = 0; i < temperaturas[0].length; i++) {
            for (int j = 0; j < temperaturas.length; j++) {
                suma += temperaturas[j][i];
            }
            media[i] = suma / temperaturas.length;
            suma = 0;
        }

        Arrays.sort(media);
        return media[temperaturas.length - 1];
    }
}
