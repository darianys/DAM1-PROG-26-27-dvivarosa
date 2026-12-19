package ud2.examen;

public class CosteViaje {
    public static void main(String[] args) {
        double km = 100;
        byte tipoCombustible = 2;
        double consumoMedio = 15;
        System.out.println(costeViaje(km, tipoCombustible, consumoMedio));
    }

    static double costeViaje(double km, byte tipoCombustible, double consumoMedio) {
        double coste = 0;
        if (km >= 1000)
            km = km / 1000;
        else if (km >= 100)
            km = km / 100;
        else
            km = km / 10;

        if (tipoCombustible == 0) {
            coste = km * consumoMedio * 1.521;
        }else if (tipoCombustible == 1) {
            coste = km * consumoMedio * 1.435;
        }else{
            coste = km * consumoMedio * 0.16591;
        }

        return coste;
    }
}
