package ud3.examen;

import java.util.Arrays;

/**
 * @author Darianys Sinayd Vivas Rosales
 *         Comprimir
 */
public class Comprimir {
    public static void main(String[] args) {
        int[] t = { 5, 5, 5, 2, 2, 7, 5, 5 };
        System.out.println(Arrays.toString(comprimir(t)));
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
        int[] consecutivos = new int[t.length];

        for (int i = 0; i < t.length; i++) {
            if (i < t.length - 1) {
                if (t[i] == t[i + 1]) {
                    contRepetido ++;
                }else{
                    consecutivos[pos] = t[i];
                    pos ++;
                    consecutivos[pos] = contRepetido; 
                    pos++;
                    contRepetido = 1;
                }
               
            }
        }

        return consecutivos;
    }
}
