package ud3.examen;
/**
 * @author Darianys Sinayd Vivas Rosales
 * NormalizarNombre
 */
public class NormalizarNombre {
    public static void main(String[] args) {
        String nombre = " ";
        System.out.println(normalizarNombre(nombre));
    }
    static String normalizarNombre(String nombre){
        
        if (nombre == null || nombre.length() == 0) {
            return "";
        }
        String nombreNormalizado = "";
        nombre = nombre.strip();
        nombre = nombre.replace("   ", " ");
        String[] nombre2 = nombre.split(" ");
        String inicial = "";
        String resto = "";

        for (int i = 0; i < nombre2.length; i++) {
            nombre2[i] = nombre2[i].toLowerCase();
            if(!nombre2[i].equalsIgnoreCase(" ")){
            inicial = String.valueOf(nombre2[i].toUpperCase().charAt(0));
            resto = nombre2[i].substring(1);
            nombreNormalizado += " " + inicial + resto;
            }
            
        }
        nombreNormalizado = nombreNormalizado.replace("De", "de")
                            .replace("Del", "del")
                            .replace("La", "la")
                            .replace("Las", "las")
                            .replace("Los", "los")
                            .replace("Y", "y");

        nombreNormalizado = nombreNormalizado.strip();
        
        return nombreNormalizado;
    }
}
