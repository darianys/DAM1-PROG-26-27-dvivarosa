package ud3.practica;

import java.util.Arrays;

public class RachaCreciente {
    public static void main(String[] args) {
        int[] t = { 1, 3, 5, 2, 4, 6};
        System.out.println(Arrays.toString(rachaCreciente(t)));
    }

    static int[] rachaCreciente(int[] t) {
        int cont = 0;
        int anterior = 0;
        int[] tAux = new int[t.length];

        if (t == null || t.length == 0) {
            System.out.println("Array vacio");
        }

        for (int i = 0; i < t.length; i++) {
                if (i != 0) {
                    if (t[i] - 1 == anterior || t[i] + 1 == anterior) {
                        cont++;
                        tAux[cont - 1] = t[i - 1];
                    }
                }
                if (cont == 0) {
                    tAux[0] = t[0];
                }
            anterior = t[i];
        }

        int[] creciente = new int[cont];
        for (int i = 0; i < creciente.length; i++) {
            creciente[i] = tAux[i];
        }

        return creciente;
    }
}
