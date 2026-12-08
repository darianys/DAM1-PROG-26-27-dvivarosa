package ud3.array;

import java.util.Random;

public class OrdenInverso {
    public static void main(String[] args) {
        final int LONGITUD = 10;
        final int MAX_RANDOM = 100;
        int[] numeros = new int[LONGITUD];
        Random rnd = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rnd.nextInt(MAX_RANDOM + 1);
            System.out.print(numeros[i] + " ");
        }

        System.out.println("");

        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i] + " ");
        }
    }

    // pasandolo como copia
    // otra forma
    static int[] invertir(int[] t) {
        int[] t2 = new int[t.length];

        for (int i = 0; i < t.length; i++)
            t2[i] = t[t.length - i - 1];

        return t2;
    }

    //otra forma de invertir
    public static String invertida(String str){
        String[] str2 = new String[str.length()];
        String str3 = "";
        str = str.toLowerCase();
        int cont = str.length() - 1;
        
        for (int i = 0; i < str.length(); i++) {
                if(i != cont || i == cont){
                    str2[cont] = String.valueOf(str.charAt(i));
                }
                cont--;
        }
        for (int i = 0; i < str2.length; i++) {
            str3 += str2[i];
        }

        return str3;
    }
}
