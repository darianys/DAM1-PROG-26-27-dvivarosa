package ud3.string;
//IA

public class Javalandia {
    public static void main(String[] args) {

        String frase = "Javalín, javalón buenos dias Darianys javalén, len, len";
        String frase2 = "";
        frase = frase.trim();
        boolean start = frase.startsWith("Javalín, javalón");
        boolean end = frase.endsWith("javalén, len, len"); 

        if (!start && !end || frase.isEmpty()) {
            System.out.println("No es el idioma de Javalandia");
        } else {
            System.out.println("Si es el idioma Javalandia");
            if (start) {
                frase2 = frase.substring(16).trim();
                if (end) {
                int indiceFin = frase2.length() - 17;
                frase2 = frase2.substring(0, indiceFin).trim();
            }
            }
            System.out.println(frase2);
        }
    }
}
