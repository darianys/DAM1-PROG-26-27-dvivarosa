package ud3.string;
//IA

public class Juego_Anagrama {
    public static void main(String[] args) {
        String str = "Camilla";
        System.out.println(generarAnagrama(str));
    }
    
    public static String generarAnagrama(String str){
        char[] letras = str.toCharArray();

        for (int i = 0; i < letras.length; i++) {
            int posAleatoria = (int) (Math.random() * letras.length);

            char aux = letras[i];
            letras[i] = letras[posAleatoria];
            letras[posAleatoria] = aux;
        }

        return new String(letras);
    }
}
