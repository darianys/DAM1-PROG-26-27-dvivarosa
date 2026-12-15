package ud3.examen.correcionCasa;

import java.util.Arrays;

/**
 * @author Darianys Sinayd Vivas Rosales
 *         Comprimir
 */
public class Comprimir3 {
    public static void main(String[] args) {
        int[] t1 = {5, 5, 5, 2, 2, 7, 5, 5};
        System.out.println(Arrays.toString(comprimir(t1)));

        int[] t2 = {1, 2, 3};
        System.out.println(Arrays.toString(comprimir(t2)));

        int[] t3 = {4, 4, 4, 4};
        System.out.println(Arrays.toString(comprimir(t3)));

        int[] t4 = {9};
        System.out.println(Arrays.toString(comprimir(t4)));
    }

    static int[] comprimir(int t[]) {
        if (t == null) {
            return null;
        }

        if (t.length == 0) {
            return t;
        }

        int contRepetido = 1;
        int pos = 0;
        int[] consecutivos = new int[t.length * 2];

        for (int i = 0; i < t.length; i++) {
            if (i < t.length - 1) {
                if (t[i] == t[i + 1]) {
                    contRepetido++;
                } else {
                    consecutivos[pos++] = t[i];
                    consecutivos[pos++] = contRepetido;
                    contRepetido = 1;
                }
            }
        }
        for (int j = 0; j < t.length; j++) {
            if (j == t.length - 1) {
                consecutivos[pos++] = t[j];
                consecutivos[pos++] = contRepetido;
            }
        }
        return Arrays.copyOf(consecutivos, pos);
    }
}
