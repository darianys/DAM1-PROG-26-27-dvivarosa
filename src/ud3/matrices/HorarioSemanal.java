package ud3.matrices;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;

public class HorarioSemanal {
    public static void main(String[] args) {
        LocalTime[][] horario = {
            {
                LocalTime.of(9, 0),
                LocalTime.of(8, 0),
                LocalTime.of(7, 0),
                LocalTime.of(10, 0),
                LocalTime.of(9, 0)
            },
            {
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(15, 0),
                LocalTime.of(17, 0),
                LocalTime.of(20, 0)
            }
        };
        System.out.println(Arrays.deepToString(horario));
    }
    public static void informeHorarioSemanal(LocalTime[][] horario){
        
        for (int i = 0; i < horario.length; i++) {
            for (int j = 0; j < horario[i].length; j++) {
                LocalTime tiempoTrabajo = Duration.between(horario[i], horario[j]);
            }
        }

    }
}
