package ud3.matrices;

import java.util.Scanner;

public class MatrizMagica2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir números: ");
        int[][] t = new int[4][4];

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[0].length; j++) {
                t[i][j] = sc.nextInt();
                //System.out.println(Arrays.deepToString(t));
            }
            //System.out.println();
        }

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[0].length; j++) {
                System.out.printf(" %-3d|",t[i][j]);
            }
            System.out.println();
        }

        sc.close();
    }

    public static boolean esMagica(int[][] t){
        boolean magica = false;
        int sumaCol = 0;
        int[] sumas = new int[t.length * 2]; 
        
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[0].length; j++) {
             if (t == null || t.length == 0 || t.length != t[0].length) {
                return false;
        } else {
            for (int k = 0; k < sumas.length; k++) {
                sumas[i] += t[i][j];
                if (sumas[i] == sumas[i]) {
                    
                } 
            }
            //sumaCol += t[i][j];
        }
            }
        }
        return magica;
    } 
}
