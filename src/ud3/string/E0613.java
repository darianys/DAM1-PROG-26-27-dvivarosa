package ud3.string;
//IA
import java.util.Scanner;

public class E0613 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine().toLowerCase();
        
        char[] letras = frase.toCharArray();

        for (int i = 0; i < letras.length; i++) {
            char actual = letras[i];

            if (Character.isLetter(actual) && actual != '\0') {
                int contador = 0;

                for (int j = i; j < letras.length; j++) {
                    if (Character.compare(actual, letras[j]) == 0) {
                        contador++;
                        letras[j] = '\0'; // La tachamos para no volver a contarla
                    }
                }

                if (contador == 1) {
                    System.out.println(actual + ": 1 vez");
                } else {
                    System.out.println(actual + ": " + contador + " veces");
                }
            }
        }
        sc.close();
    }
}
