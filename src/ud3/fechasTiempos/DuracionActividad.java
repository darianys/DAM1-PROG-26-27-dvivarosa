package ud3.fechasTiempos;

import java.time.Duration;
import java.time.LocalTime;

public class DuracionActividad {
    public static void main(String[] args) {
        LocalTime inicio = LocalTime.of(13, 15, 30);
        LocalTime finalizado = LocalTime.of(15, 45, 40);
        Duration actividad = Duration.between(inicio, finalizado);
        
        long hr = actividad.toHours();
        long min = actividad.toMinutes();
        long sg = actividad.toSeconds();

        //String formateo = String.format("%02d:%02d:%02d", hr,min,sg);

        System.out.println("Hora de inicio: " + inicio);
        System.out.println("Hora de fin: " + finalizado);
        System.out.println("Hora de duración: " + hr + " horas  " + min + " minutos  " + sg + " Segundos");
    }
}
