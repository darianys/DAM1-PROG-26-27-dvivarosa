package ud3.fechasTiempos;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Cumple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir fecha de nacimiento (formato año/mes/día): ");
        int year = sc.nextInt();
        int month = sc.nextInt();
        int day = sc.nextInt();
        sc.close();

        LocalDate hoy = LocalDate.now();
        LocalDate cumpleEsteYear = LocalDate.of(hoy.getYear(), month, day);
        Period proximo = Period.between(hoy, cumpleEsteYear);

        int y = proximo.getYears();
        int m = proximo.getMonths();
        int d = proximo.getDays();

        if (cumpleEsteYear.isBefore(hoy)) {
            System.out.println(cumpleEsteYear.plusYears(1));
        }else{
            System.out.println("Próximo cumpleaños: ");
            System.out.println(y + "-" + m + "-" + d);
        }
    }
}
