package ud2.examen;

import java.util.Scanner;

public class Enquisa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quieres realizar la encuesta? (-1 para no, 0 para si y -2 para encuesta finalizada");
        int respuesta = sc.nextInt();
        int contAfirmativo = 0;
        int contCCTI = 0;
        int contDVRV = 0;
        int contIABD = 0;
        int contMorning = 0;
        int contAfternoon = 0;
        int contIndiferente = 0;

        while (respuesta != -2) {
            if (respuesta == -1) {
                System.out
                        .println("Quieres realizar la encuesta? (-1 para no, 0 para si y -2 para encuesta finalizada)");
                respuesta = sc.nextInt();
            }

            if (respuesta == 0) {
                System.out.println(
                        "Cando remates o ciclo superior, estarías interesad@ en continuar formándote no IES Chan do Monte facendo un Curso de Especialización?");
                System.out.println("(2 en caso afirmativo y -1 en caso negativo)");
                System.out.println("-------------------------------------------------------------");
                respuesta = sc.nextInt();

                if (respuesta == 2) {
                    contAfirmativo++;
                    System.out.println("Cal dos tres cursos de especialización che gustaría que ofertara o centro?");
                    System.out.println( "----------------------------------------------------------------------------");
                    System.out.println("Ciberseguridad en desarrollos de las tecnologias de la información (3)");
                    System.out.println("Desarrollo de videojuegos y realidad virtual (4)");
                    System.out.println("Inteligencia artifcial y big data (5)");
                    respuesta = sc.nextInt();

                    if (respuesta == 3)
                        contCCTI++;
                    else if (respuesta == 4)
                        contDVRV++;
                    else
                        contIABD++;

                    System.out.println(
                            " Preferirías que as clases foran pola mañá (6), pola tarde (7) ou éche indiferente? (8)");
                    respuesta = sc.nextInt();

                    if (respuesta == 6)
                        contMorning++;
                    else if (respuesta == 7)
                        contAfternoon++;
                    else
                        contIndiferente++;
                }
            }

            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("Quieres realizar la encuesta? (-1 para no, 0 para si y -2 para encuesta finalizada)");
            respuesta = sc.nextInt();
        }
        sc.close();

        if (contAfirmativo > 0) {
            double mediaCCTI = (double) contCCTI / contAfirmativo * 100;
            double mediaDVRV = (double) contDVRV / contAfirmativo * 100;
            double mediaIABD = (double) contIABD / contAfirmativo * 100;
            double mediaMorning = (double) contMorning / contAfirmativo * 100;
            double mediaAfeternoon = (double) contAfternoon / contAfirmativo * 100;
            double mediaIndiferente = (double) contIndiferente / contAfirmativo * 100;

            System.out.printf("Media de personas interesadas por CCTI: %2.f", mediaCCTI);
            System.out.printf("Media de personas interesadas por DVRV: %2.f", mediaDVRV);
            System.out.printf("Media de personas interesadas por IABD: %2.f", mediaIABD);
            System.out.printf("Media de personas interesadas por horario de mañana: %2.f", mediaMorning);
            System.out.printf("Media de personas interesadas por horario de tarde: %2.f", mediaAfeternoon);
            System.out.println("Media de personas a favor de horario indiferente: %2.f", mediaIndiferente);
        } else {
            System.out.println("Nadie estuvo interesado");
        }

    }
}
