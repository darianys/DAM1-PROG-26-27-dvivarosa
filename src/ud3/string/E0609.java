package ud3.string;

import java.util.Scanner;

public class E0609 {
    public static void main(String[] args) {
        String finalizar = "fin";
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir palabra (fin para terminar): ");
        String frase = sc.nextLine();
        String newString = "";

        while (!frase.equalsIgnoreCase(finalizar)) {
            newString += " " + frase;
            newString = newString.trim();

            System.out.println("Introducir la siguiente palabra: ");
            frase = sc.nextLine();
        }
        sc.close();

        System.out.println(newString);
    }
}
