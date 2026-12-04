package ud3.string;

public class InvertirCadena {
    public static void main(String[] args) {
        String oracion = "Hola Mundo";
        System.out.println(invertirCadena(oracion));
        
    }
    static String invertirCadena(String cad){
        String cad2 = "";
        for (int i = cad.length() - 1; i >= 0; i--) {
            cad2 += cad.charAt(i);
        }
        return cad2;
    }

}
