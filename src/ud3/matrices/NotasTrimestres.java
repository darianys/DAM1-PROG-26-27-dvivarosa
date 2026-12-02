package ud3.matrices;

import java.util.Random;
import java.util.Scanner;

public class NotasTrimestres {
    public static void main(String[] args) {
        // agregar un scanner para que vaya leyendo las notas
        Random rnd = new Random();
        int contTris = 1;
        int contAlumnos = 0;
        int alumnos = 5;
        int trimestres = 3;
        int[][] notas = new int[alumnos][trimestres];

        for (int i = 0; i < alumnos; i++) {
            for (int j = 0; j < trimestres; j++) {
                notas[i][j] = rnd.nextInt(0, 10 + 1);
            }
        }

        for (int j = 0; j < notas[0].length; j++) {
            System.out.printf("Tri  %-3d|", contTris);
            contTris++;
        }
        System.out.println();

        for (int i = 0; i < alumnos; i++) {
            for (int j = 0; j < trimestres; j++) {
                System.out.printf("%-8d|", notas[i][j]);
            }
            contAlumnos++;
            System.out.println("  Alumno " + contAlumnos);
        }

        System.out.println("Introducir el alumno del que se quiera saber la media: ");
        Scanner sc = new Scanner(System.in);
        int alumno = sc.nextInt();

        while (alumno != -1) {
            System.out.println(media(notas, alumno));

            System.out.println();
            System.out.println("Introducir el alumno del que se quiera saber la media (-1 para salir): ");
            alumno = sc.nextInt();
        }
        sc.close();
    }

    public static double media(int notas[][], int alumno) {
        int suma = 0;
        int contNotas = 0;

        for (int j = 0; j < notas[alumno - 1].length; j++) {
            suma += notas[alumno - 1][j];
            contNotas++;
        }

        return (double) suma / contNotas;
    }
}
