package ud3.examen.correcionCasa;

import java.util.Arrays;
/**
 * @author Darianys Sinayd Vivas Rosales
 *         Comprimir
 */
public class Comprimir2 {
    public static void main(String[] args) {
        int[] t = {9};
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
        int[] consecutivos = new int[t.length * 2];

        for (int i = 0; i < t.length; i++) {
            if (i < t.length - 1 && t[i] == t[i + 1]) {
                    contRepetido ++;
                }else{
                    consecutivos[pos++] = t[i];
                    consecutivos[pos++] = contRepetido; 
                    contRepetido = 1;
            }
        }

        return Arrays.copyOf(consecutivos, pos);
    }
}
