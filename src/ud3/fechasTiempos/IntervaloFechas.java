package ud3.fechasTiempos;

import java.time.LocalDate;
import java.time.Period;

public class IntervaloFechas {
    public static void main(String[] args) {
        LocalDate hoy = LocalDate.now();
        LocalDate otra = LocalDate.of(2023, 07, 26);
        Period tiempo = Period.between(otra, hoy);
        
        int year = tiempo.getYears();
        int mes = tiempo.getMonths();
        int dia = tiempo.getDays();

        System.out.println("Tiempo transcurrido es de: " + year + " años  " + mes + " meses  " + dia + " dias");   
    }
}
