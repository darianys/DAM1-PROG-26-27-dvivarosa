package ud3.string;

public class Espacios {
    public static void main(String[] args) {
        String oracion = "Buenos dias";
        System.out.println(contarEspacios(oracion));
        
    }

    static int contarEspacios(String cad){
        int espaciosBlanco = 0;
        
        for (int i = 0; i < cad.length(); i++) {
            if (Character.isWhitespace(cad.charAt(i))) {
                espaciosBlanco++;
            }
        }
        return espaciosBlanco;
    }
}
