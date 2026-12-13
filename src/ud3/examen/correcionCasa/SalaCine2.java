package ud3.examen.correcionCasa;

import java.util.Arrays;

public class SalaCine2 {
    public static void main(String[] args) {
        boolean[][] sala = {
                { true, true, false, false, true, false },
                { false, false, false, true, false, false },
                { true, false, false, false, false, true }
        };
        System.out.println(Arrays.toString(buscarAsientos(sala, 4)));

    }

    static int[] buscarAsientos(boolean[][] sala, int n) {
        int[] disponible = new int[n];
        int puestosLibres = 0;
        int primerAsiento = 0;
        for (int i = 0; i < sala.length; i++) {
            for (int j = 0; j < sala[i].length; j++) {
                if (j != 0 && (j != sala.length - 1 || sala[i][j + 1] == true) && sala[i][j - 1] == true) {
                    puestosLibres++;
                    if (primerAsiento == 0) {
                        primerAsiento++;
                        if (puestosLibres >= n) {
                            disponible[i] = primerAsiento;
                        }
                    }
                }

            }

            primerAsiento = 0;
        }
        return  Arrays.copyOf(disponible, n);
    }
}
