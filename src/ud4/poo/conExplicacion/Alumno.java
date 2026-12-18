package ud4.poo.conExplicacion;

import java.time.LocalDate;
import java.util.Scanner;

import ud3.practica.foreach;

public class Alumno {
    // public para poder usarlos porque estan en distintos
    // directorios/paquetes/carpetas
    // se les llama atributos de clase
    // si una variable sin inicializar o referenciarse hacia un objeto será null, si
    // son datos umericos 0 y si es boolean será false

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

        // Mostrar
        for (Alumno alumno : alumnos) {
           // AlumnoLeerMostrar.mostrar(alumno);
        }
    }

     String iniciales() {
        String iniciales = nombre.charAt(0) + " " + apellido1.charAt(0) + " " + apellido2.charAt(0);
        return iniciales.toUpperCase();
    }

    public String nombreUsuario() {
        apellido1 = apellido1.substring(0, Math.min(4, apellido1.length()));
        apellido2 = apellido2.substring(0, Math.min(4, apellido2.length()));
        String usuario = String.valueOf(nombre.charAt(0)) + apellido1.substring(0) + apellido2.substring(0);
        return usuario.toLowerCase();
    }

    String[] nombreCompleto = new String[alumnos.length()];
}
