package ud3.practica;

public class PreguntaMasDificil {
    public static void main(String[] args) {
        double[][] notas = {
                { 4, 10, 0, 8 },
                { 8, 2, 9.5, 3 },
                { 2, 1, 0, 0 },
                { 9, 6, 0, 0 },
                { 10, 3, 10, 9,5 }
        };
        System.out.print(mediaPreguntaMasDificil(notas));
    }

    static double mediaPreguntaMasDificil(double[][] notas) {
        double preguntaMasDificil = 0;
        double media = Double.MAX_VALUE;
        double mediaNueva = 0;

        for (int i = 0; i < notas[0].length; i++) {
            double suma = 0;
            for (int j = 0; j < notas.length; j++) {
                suma += notas[j][i];
            }

            media = suma / 5;

            if (media < mediaNueva) {
                preguntaMasDificil = media;
            }
            mediaNueva = media; 
        }

        return preguntaMasDificil;
    }
}
