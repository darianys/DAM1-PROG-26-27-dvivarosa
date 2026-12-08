package ud3.string;

import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir una frase: ");
        String frase = sc.nextLine();
        sc.close();

        System.out.println(esPalindromo(frase));
    }

    public static boolean esPalindromo(String str) {
        String newString1 = "";
        String newString2 = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            if (!Character.isWhitespace(str.charAt(i))) {
                newString1 += str.charAt(i);
            }
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                newString2 += str.charAt(i);
            }
        }
        return newString2.strip().equalsIgnoreCase(newString1.strip());
    }
}
