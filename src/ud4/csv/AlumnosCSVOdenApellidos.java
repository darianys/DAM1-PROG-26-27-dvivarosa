package ud4.csv;

import java.time.LocalDate;

import ud4.poo.conExplicacion.Alumno;
import ud4.poo.conExplicacion.AlumnoLeerMostrar;
import util.Ficheros;

public class AlumnosCSVOdenApellidos {
    public static void main(String[] args) {
        String[] lineasFichero = Ficheros.leerLineas("src\\ud4\\csv\\alumnos.csv");//debo poner doble \\

        Alumno[] alumnos = new Alumno[lineasFichero.length - 1];
        //pongo que empieza en 1 para que se salte la cabecera del csv
        for (int i = 1; i < lineasFichero.length; i++) {
            //guardo los datos y luego los separo
            String[] atributos = lineasFichero[i].split(";");

            //muestra cada uno
            Alumno alumno = new Alumno();
            alumno.nombre = atributos[0];
            alumno.apellido1 = atributos[1];
            alumno.apellido2 = atributos[2];
            alumno.fechaNacimiento = LocalDate.parse(atributos[3]);
            alumno.notaProgramacion = Double.parseDouble(atributos[4]);
            alumno.notaContornos = Double.parseDouble(atributos[5]); 

            alumnos[i--] = alumno;
        }

        for (Alumno alumno : alumnos) {
            System.out.println(alumno.nombreUsuario());
        }
    }
}
