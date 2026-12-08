package ud3.practica;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class HoraFeliz {
    public static void main(String[] args) {
        Random rnd = new Random();
        int h2 = rnd.nextInt(0, 23);
        int min2 = rnd.nextInt(0, 59);

        LocalTime horaActual = LocalTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
        String textHoraActual = horaActual.format(formato);

        LocalTime horaFeliz = LocalTime.of(h2, min2);
        String textHoraF = horaFeliz.format(formato);

        LocalTime parseHoraActual = LocalTime.parse(textHoraActual, formato);
        LocalTime parseHoraF = LocalTime.parse(textHoraF, formato);

        if (textHoraActual.equalsIgnoreCase(textHoraF)) {
            System.out.println("Ya estamos en la hora feliz");
        } else if (parseHoraActual.isAfter(parseHoraF)) {
            System.out.println("Ya paso la hora feliz");
        }else{
            System.out.println("Aún no ha pasado la hora feliz");
            Duration nanosgtHF = Duration.between(parseHoraActual, parseHoraF);
            long minutos = nanosgtHF.toMinutes();
            System.out.println("Faltan: " + minutos + " minutos");
        }

        System.out.println("Hora Actual - " + textHoraActual);
        System.out.println("Hora Feliz - " + textHoraF);
    }
}
