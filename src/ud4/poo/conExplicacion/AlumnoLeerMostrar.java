package ud4.poo.conExplicacion;

import java.time.LocalDate;
import java.util.Scanner;

import ud4.poo.Alumno;

public class AlumnoLeerMostrar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // y lo paso como parametro para saber usarlo
        Alumno alumno = leerAlumno(sc);
        mostrar(alumno);

    }

    // y lo agrego como parametro
    public static Alumno leerAlumno(Scanner sc) {
        // Scanner sc = new Scanner(System.in);
        // lo recomendado es que se ponga en el programa principal y se cierre ahí

        //se crea el objeto:
        Alumno alumno = new Alumno();
        //se piden los datos
        System.out.println("Nombre: ");
        alumno.nombre = sc.nextLine();

        System.out.println("Primer apellido: ");
        alumno.apellido1 = sc.nextLine();

        System.out.println("Segundo apellido: ");
        alumno.apellido2 = sc.nextLine();

        System.out.println("Fecha nacimiento AAAA-MM-DD");
        alumno.fechaNacimiento = LocalDate.parse(sc.nextLine());

        System.out.println("Nota PROG: ");
        alumno.notaProgramacion = sc.nextDouble();

        System.out.println("Nota contornos: ");
        alumno.notaContornos = sc.nextDouble();
        return alumno;
        // ya con esto se puede devolver varios valores como una única estructura
    }

    public static void mostrar(Alumno alumno) {
        System.out.println("Nombre: " + alumno.nombre);

        System.out.println("Primer apellido: " + alumno.apellido1);

        System.out.println("Segundo apellido: " + alumno.apellido2);

        System.out.println("Fecha nacimiento AAAA-MM-DD" + alumno.fechaNacimiento);

        System.out.println("Nota PROG: " + alumno.notaProgramacion);

        System.out.println("Nota contornos: " + alumno.notaContornos);
    }
}
