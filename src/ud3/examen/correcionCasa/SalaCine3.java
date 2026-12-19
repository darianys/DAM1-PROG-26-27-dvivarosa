package ud3.examen.correcionCasa;

import java.util.Arrays;

/**
 * @author Darianys Sinayd Vivas Rosales
 *         SalaCine
 */
public class SalaCine3 {
    public static void main(String[] args) {
        boolean[][] sala = {
                { false, false, true, true, false, true },
                { true, true, true, false, true, true },
                { false, true, true, true, true, false }
        };
        System.out.println(Arrays.toString(buscarAsientos(sala, 4)));
    }

    static int[] buscarAsientos(boolean[][] sala, int n) {
        int disponible = 0;
        int[] asientos = new int[2];
        int fila = 0;
        int pos = 0;
        int columna = 0;

        for (int i = 0; i < sala.length; i++) {
            for (int k = 0; k < sala[i].length; k++) {
                if (sala[i][k] == false) {
                        disponible = 0;
                    }
                if (sala[i][k] == true) {
                    disponible++;
                    
                    if (disponible == 1) {
                        fila = i;
                        columna = k;
                    }
                    if (disponible == n) {
                        asientos[pos++] = fila;
                        asientos[pos++] = columna;
                        break;
                    }
                }
            }
            
            if (disponible != n) {
                fila = 0;
                columna = 0;
            }else{
                return Arrays.copyOf(asientos, pos);
            }
            disponible = 0;
        }

        return null;
    }
}
