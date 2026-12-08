package ud3.practica;

public class foreach {
    public static void main(String[] args) {
        int[] puntos = { 5, 10, 15 };
        for (int p : puntos) {
            p = p * 2;
            System.out.println(p);
        }
    }
}
