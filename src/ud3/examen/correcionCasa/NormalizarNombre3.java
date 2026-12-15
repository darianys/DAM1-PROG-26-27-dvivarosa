package ud3.examen.correcionCasa;

/**
 * @author Darianys Sinayd Vivas Rosales
 *         NormalizarNombre
 */
public class NormalizarNombre3 {
    public static void main(String[] args) {
        String nombre = "ÁLVARO y ÍÑIGO";
        System.out.println(normalizarNombre(nombre));

        String nombre2 = "ana delia";
        System.out.println(normalizarNombre(nombre2));

        String nombre3 = "x";
        System.out.println(normalizarNombre(nombre3));

        String nombre4 = null;
        System.out.println(normalizarNombre(nombre4));
    }

    static String normalizarNombre(String nombre) {

        if (nombre == null || nombre.length() == 0 || nombre == " ") {
            return "";
        }

        String nombreNormalizado = "";
        nombre = nombre.strip();
        String[] particula = { "de", "del", "las", "la", "los", "y" };
        String[] nombre2 = nombre.split(" ");
        String resto = "";
        int contParti = 0;

        for (int i = 0; i < nombre2.length; i++) {
            if (nombre2[i].isEmpty()) {
                continue;
            }
            char inicial = Character.toUpperCase(nombre2[i].charAt(0));
            for (int j = 0; j < nombre2.length; j++) {
                if (nombre2[i].equalsIgnoreCase(particula[j])) {
                    resto = nombre2[i].substring(0).toLowerCase();
                    nombreNormalizado += " " + resto;
                    contParti++;
                }
            }
            if (contParti < 1) {
                resto = nombre2[i].substring(1).toLowerCase();
                nombreNormalizado += " " + inicial + resto;
            }
            contParti = 0;
        }
        nombreNormalizado = nombreNormalizado.strip();

        return nombreNormalizado;
    }
}
