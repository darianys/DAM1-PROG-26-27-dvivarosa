package ud3.practica;

import java.util.Arrays;

public class Repetidos {
    public static void main(String[] args) {
        int números[] = { 1, 3, 5, 3, 7, 4, 2, 8, 2, 4, 6, 2, 6 };
        System.out.println(Arrays.toString(repetidos(números)));
    }

    static int[] repetidos(int t[]) {
        int[] tAux = new int[t.length];
        int cont = 0;

        Arrays.sort(t);
        for (int i = 0; i < t.length; i++) {
            if (i < t.length - 1) {
                if (t[i] == t[i + 1] && (i == 0 || t[i] != t[i - 1])) {
                    tAux[cont] = t[i];
                    cont++;
                }
            }
           
        }
            int[] tAux2 = new int[cont];
            for (int j = 0; j < tAux2.length; j++) {
                tAux2[j] = tAux[j];
            }
        return tAux2;
    }
}
