package ud3.practica;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ControlTurno {
    public static void main(String[] args) {
        final int HORA = 7;
        final int MINUTOS = 30;


        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir hora de entrada (formato HH:mm): ");
        int h = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Minutos de descanso: ");
        int descanso = sc.nextInt();

        int horaSalida = h + HORA;
        int minSalida = m + MINUTOS + descanso;
        
        if (minSalida > 59) {
            horaSalida = horaSalida + 1;
            minSalida = minSalida - 60;
        }

        LocalTime salida = LocalTime.of(horaSalida, minSalida);
        System.out.println("Hora de salida: " + salida);
    }
}
