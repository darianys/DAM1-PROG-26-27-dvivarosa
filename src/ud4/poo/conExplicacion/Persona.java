package ud4.poo.conExplicacion;

public class Persona {
    //Atributos globales
    String nombre;
    byte edad;
    double estatura;
    //final String dni = null; //una vez asignado no podrá cambiarse

    void saludar(String nombre){
        //esto sería el nombre de este objeto(el actual)

        //también se puede especificar así: this.nombre
        //sería el nombre de este objeto, así es de forma clara cual agarrará
        System.out.println(nombre + this.nombre);
        System.out.println("Encantado de conocerte");
    }

    void cumplirYears(){
        //para que devuelva la edad que cumple
        edad++;
    }

    void crecer(double incremento){
        //incrementa lo que se ingrese
        estatura += incremento;
    }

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

        //agarra el nombre del objeto p 
        p.saludar();
        p.cumplirYears();
        System.out.println("Edad de " + p.nombre + ": " + p.edad + " años");

        p.crecer(0.03);
        System.out.println(p.nombre + " mide: " + String.format("%.2f", p.estatura) + "cm");

        System.out.println(p);//imprime la referencia
        System.out.println(p2);//imprime la referencia
        System.out.println("Fin del programa");

        //!!!Cuando una objeto vale null no se puede acceder a sus atributos
        //Cuando la objeto no referencia nada el recolector de basura se lo llevrá

    }
}
