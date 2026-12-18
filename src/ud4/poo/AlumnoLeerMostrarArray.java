package ud4.poo;

import java.util.Scanner;

import ud4.poo.conExplicacion.Alumno;
import ud4.poo.conExplicacion.AlumnoLeerMostrar;

public class AlumnoLeerMostrarArray {
public static void main(String[] args) {
    Alumno[] alumnos = new Alumno[30];

    Scanner sc = new Scanner(System.in);
    for (int i = 0; i < alumnos.length; i++) {
        alumnos[i] = AlumnoLeerMostrar.leerAlumno(sc);
    } 

    for (Alumno alumno : alumnos) {
        AlumnoLeerMostrar.mostrar(alumno); //chequear
    }
}
}
