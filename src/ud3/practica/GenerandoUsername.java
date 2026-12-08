package ud3.practica;

public class GenerandoUsername {
    public static void main(String[] args) {
        String nom = "Ángel";
        String apell1 = "Cos";
        String apell2 = "de la Torre";

        System.out.println(getUsername(nom, apell1, apell2));

    }

    static String getUsername(String nombre, String ap1, String ap2) {
        String user = "";
        nombre = quitar(nombre);
        ap1 = quitar(ap1);
        ap2 = quitar(ap2);

        int tamAp1 = Math.min(4, ap1.length());
        int tamAp2 = Math.min(4, ap2.length());

        nombre = Character.toString(nombre.charAt(0));
        user += nombre + ap1.substring(0, tamAp1) + ap2.substring(0, tamAp2);
        user = user.toLowerCase();

        return user;
    }

    static String quitar(String text) {
        return text.replace('á', 'a')
                .replace('é', 'e')
                .replace('í', 'i')
                .replace('ó', 'o')
                .replace('ú', 'u')
                .replace('Á', 'A')
                .replace('É', 'E')
                .replace('Í', 'I')
                .replace('Ó', 'O')
                .replace('Ú', 'U')
                .replace(" ", "");
    }
}
