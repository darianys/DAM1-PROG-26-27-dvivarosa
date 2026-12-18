package ud4.poo.conExplicacion;

import java.time.LocalDate;
import java.util.Scanner;

public class AlumnoLeerMostrar {
    // formato csv da casos de pruebas
    String nombre;
    String apellido1;
    String apellido2;
    LocalDate fechaNacimiento;
    double notaProgramacion;
    double notaContornos;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alumno alumno = leerAlumno(sc);
        mostrar(); //

    }

    // y lo agrego como parametro
    public static Alumno leerAlumno(Scanner sc) {
        // Scanner sc = new Scanner(System.in);
        // lo recomendado es que se ponga en el programa principal y se cierre ahí

        // se crea el objeto:
        Alumno alumno = new Alumno();
        // se piden los datos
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

    // le quito parametros y le pongo el this
    void mostrar() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Primer apellido: " + this.apellido1);
        System.out.println("Segundo apellido: " + this.apellido2);
        System.out.println("Fecha nacimiento AAAA-MM-DD" + this.fechaNacimiento);
        System.out.println("Nota PROG: " + this.notaProgramacion);
        System.out.println("Nota contornos: " + this.notaContornos);
    }
}
