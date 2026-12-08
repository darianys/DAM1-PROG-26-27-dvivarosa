package ud3.string.patrones;

import java.util.Scanner;

public class Matriculas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducir matrícula: ");
        String matricula = sc.nextLine();

        if (esMatricula(matricula)) {
           System.out.println("Matrícula correcta"); 
        }

        while (!esMatricula(matricula)) {
            System.out.println("Matrícula incorrecta, introducirla nuevamente: ");
            matricula = sc.nextLine();

            if (esMatricula(matricula)) {
           System.out.println("Matrícula correcta"); 
        }
        }
        sc.close();
    }

    static boolean esMatricula(String matricula){
        return matricula.matches("([0-9]{4}[A-Z]{3})");
    }

    static boolean esCedula(String cedula){
        return cedula.matches("(V[0-9]{8})");
    }

    static boolean esPassport(String passport){
        return passport.matches("([XYZ]{1}[0-9]{7}[A-Z]{1})");
    }
}
