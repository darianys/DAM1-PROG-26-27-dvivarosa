package ud4.poo;

public class Persona {
    //Atributos globales
    String nombre;
    byte edad;
    double estatura;
    //final String dni = null; //una vez asignado no podrá cambiarse

    public static void main(String[] args) {
        //Uso la clase y la declaro de esta forma:
        //Se instancia con el operador new
        //esto referencia a lo que contiene la clase Persona
        //puedo verlo con debug en los componentes de p
        //el orden en que esos se muestran es del que tiene menor a mayor tamaño
        Persona p = new Persona();
        //con el operador . podré acceder a los atributos declarados en la clase(globales)
        p.edad = 18;
        p.nombre = "D";
        p.estatura = 170.6;
        System.out.println(p.nombre + " "  + p.edad);

        //o
        Persona p2;
        p2 = new Persona();
        //puedo asignarle a p2 el valor de p:
        //p2 = p

        System.out.println(p);//imprime la referencia
        System.out.println(p2);//imprime la referencia
        System.out.println("Fin del programa");

        //!!!Cuando una objeto vale null no se puede acceder a sus atributos
        //Cuando la objeto no referencia nada el recolector de basura se lo llevrá

    }
}
