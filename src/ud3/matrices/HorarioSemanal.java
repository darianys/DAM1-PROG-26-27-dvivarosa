package ud3.matrices;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;

public class HorarioSemanal {
    public static void main(String[] args) {
        LocalTime[][] horario = {
                {
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0)
                },
                {
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0)
                }
        };

        informeHorarioSemanal(horario);

    }

    public static void informeHorarioSemanal(LocalTime[][] horario) {
        long totalSegTrabajados = 0;
        int maxSegTrabajados = -1;
        int diaMasTrabajado = -1;
        LocalTime horaSalidaMasTarde = LocalTime.of(0, 0, 0);
        int diaSalidaMasTarde = -1;

        for (int i = 0; i < horario[0].length; i++) {
            LocalTime entrada = horario[0][i];
            LocalTime salida = horario[1][i];

            Duration duracion = Duration.between(entrada, salida);
            long seg = duracion.getSeconds();

            totalSegTrabajados += seg;
            if (seg > maxSegTrabajados) {
                totalSegTrabajados = seg;
                diaMasTrabajado = i;
            }

            if (!horaSalidaMasTarde.isAfter(horaSalidaMasTarde)) {
                horaSalidaMasTarde = salida;
                diaSalidaMasTarde = i;
            }
            
        System.out.println("Segundos trabajdos día " + i + ": " + seg);
        }
        System.out.println("Total de segundos trabajados esta semana: " + totalSegTrabajados);
        System.out.println("Día que más ha trabajado: " + diaMasTrabajado + " (" + totalSegTrabajados + ")");
        System.out.println("Día que ha salido más tarde: " + diaSalidaMasTarde);
    }
}
