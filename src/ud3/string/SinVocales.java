package ud3.string;

public class SinVocales {
    public static void main(String[] args) {
        String oracion = "Hola";
        System.out.println(sinVocales(oracion));
        System.out.println(sinVocales2(oracion));

    }

    // sin el método esVocal
    static String sinVocales(String cad) {
        String newString = "";
        String vocales = "aeiouAEIOU";

        for (int i = 0; i < cad.length(); i++) {
            char letra = cad.charAt(i);
            cad.charAt(i);
            if (vocales.indexOf(letra) == -1) {
                newString += letra;
            }
        }
        return newString;
    }

    // Con el método esVocal
    static String sinVocales2(String cad) {
        String newString = "";
        for (int i = 0; i < cad.length(); i++) {
            char letra = cad.charAt(i);
            if (!esVocal(letra)) {
                newString += letra;
            }
        }
        return newString;
    }

    static boolean esVocal(char ch) {
        String vocales = "aeiouAEIOU";
        return vocales.contains(String.valueOf(ch));
    }

}
