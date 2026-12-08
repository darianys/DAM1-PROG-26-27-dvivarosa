package ud3.string;

public class ContarOcurrencias {
    public static void main(String[] args) {
        String oracion = "Es de noche porque son las nueve de la noche";
        System.out.println(contarOcurrencias(oracion, "noche"));
    }

    public static int contarOcurrencias(String frase, String palabra) {
        int cont = 0;
        String[] palabras = frase.split(" ");
        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].equalsIgnoreCase(palabra)) {
                cont++;
            }
        }
        return cont;
    }
}
