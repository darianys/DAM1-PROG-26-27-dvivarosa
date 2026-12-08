package ud3.fechasTiempos;

import java.time.LocalTime;

public class BosDiasTardesNoites {
    public static void main(String[] args) {
        LocalTime horaAhorita = LocalTime.now();
        int hora = horaAhorita.getHour();
        if (hora >= 7 && hora <= 13) {
            System.out.println("Buenos días");
        }else if (hora >= 14 && hora <= 20) {
            System.out.println("Buenas tardes");
        }else{
            System.out.println("Buenas noches");
        }
    }
}
