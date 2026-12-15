package ud4.poo;

import java.time.LocalDate;
import java.util.Scanner;

import ud4.poo.conExplicacion.AlumnoLeerMostrar;

public class Alumno {
    //public para poder usarlos porque estan en distintos directorios/paquetes/carpetas
    public String nombre;
    public String apellido1;
    public String apellido2;
    public LocalDate fechaNacimiento;
    public double notaProgramacion;
    public double notaContornos;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alumno[] alumnos = new Alumno[30];


        for (int i = 0; i < alumnos.length; i++) {
          alumnos[i] = AlumnoLeerMostrar.leerAlumno(sc);
        }
        sc.close();

        //Mostrar
        for (Alumno alumno : alumnos) {
            AlumnoLeerMostrar.mostrar(alumno);
        }
    }
}
