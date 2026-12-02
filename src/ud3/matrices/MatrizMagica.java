package ud3.matrices;

import java.util.Scanner;

public class MatrizMagica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir números para la matriz 4x4: ");
        int[][] t = new int[4][4];

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[0].length; j++) {
                t[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[0].length; j++) {
                System.out.printf(" %-3d|", t[i][j]);
            }
            System.out.println();
        }

        if (esMagica(t)) {
            System.out.println("La matriz es mágica");
        } else {
            System.out.println("La matriz NO es mágica.");
        }

        sc.close();
    }

    public static boolean esMagica(int[][] t) {
        // falta tratar si los elementos son 0
        // Y que se comparen que todas las filas y columnas sean del mismo número
        if (t == null || t.length == 0 || t.length != t[0].length) {
            return false;
        }

        int sumaPrincipal = 0;

        for (int j = 0; j < t.length; j++) {
            sumaPrincipal += t[0][j];
        }

        for (int i = 1; i < t.length; i++) {
            int sumaFilaActual = 0;
            for (int j = 0; j < t[i].length; j++) {
                sumaFilaActual += t[i][j];
            }

            if (sumaFilaActual != sumaPrincipal) {
                return false;
            }
        }

        for (int j = 0; j < t.length; j++) {
            int sumaColumnaActual = 0;
            for (int i = 0; i < t[0].length; i++) {
                sumaColumnaActual += t[i][j];
            }

            if (sumaColumnaActual != sumaPrincipal) {
                return false;
            }
        }

        return true;
    }
}
