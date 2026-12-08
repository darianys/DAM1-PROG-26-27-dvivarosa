package ud3.string;

public class Codificar {
    public static void main(String[] args) {
        char[] conjunto1 = { 'd', 'a', 'r', 'i', 'e', 's' };
        char[] conjunto2 = { 'f', 'r', 'o', 'v', 'l', 'i' };
        char c = 'i';
        String palabra = "darianys";

        System.out.println(codifica(conjunto1, conjunto2, c));
        System.out.println(codifica(conjunto1, conjunto2, palabra));
    }

    public static char codifica(char conjunto1[], char conjunto2[], char c) {
        String[] c1 = new String[conjunto1.length];
        String[] c2 = new String[conjunto2.length];
        String caracter = String.valueOf(Character.toLowerCase(c));

        for (int i = 0; i < conjunto1.length; i++) {
            c1[i] = String.valueOf(conjunto1[i]);
            c2[i] = String.valueOf(conjunto2[i]);
            if (c1[i].equals(caracter)) {
                c1[i] = c1[i].replace(conjunto1[i], conjunto2[i]);
                c = c1[i].charAt(0);
            }
        }
        return c;
    }

    static String codifica(char[] conjunto1, char[] conjunto2, String palabra) {
        String[] c1 = new String[conjunto1.length];
        String[] c2 = new String[conjunto2.length];
        String[] p2 = new String[palabra.length()];

        for (int i = 0; i < conjunto1.length; i++) {
            p2[i] = String.valueOf(palabra.charAt(i));
            for (int j = 0; j < p2.length; j++) {
                c1[j] = String.valueOf(conjunto1[j]);
            c2[j] = String.valueOf(conjunto2[j]);
                if (c1[j].equalsIgnoreCase(p2[i])) {
                    c1[j] = c1[j].replace(conjunto1[j], conjunto2[j]);
                    p2[i] = p2[i].replace(p2[i], c1[j]);
                    palabra += p2[i];
                }
            }
        }
        return palabra;
    }

    /*
     * Alternativa:
     * public static char codifica(char conjunto1[], char conjunto2[], char c) {
     * char letraMin = Character.toLowerCase(c);
     * 
     * for (int i = 0; i < conjunto1.length; i++) {
     * if (conjunto1[i] == letraMin) {
     * return Character.toLowerCase(conjunto2[i]);
     * }
     * }
     * return letraMin;
     * }
     */
}
