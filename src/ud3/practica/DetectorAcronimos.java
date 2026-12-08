package ud3.practica;

public class DetectorAcronimos {
    public static void main(String[] args) {
        String frase = "Desarrolo de aplicaciones multiplataforma";
        String siglas = "DAM";
        System.out.println(esAcronimo(frase, siglas));
    }
    static boolean esAcronimo(String frase, String siglas){
        String[] frase2 = frase.split(" ");
        String[] conectores = {"de", "del"};
        String siglas2 = "";
        
        for (int i = 0; i < frase2.length; i++) {
            for (int j = 0; j < conectores.length; j++) {
             if(frase2[i].equalsIgnoreCase(conectores[j])){
                frase2[i] = "0";
            }   
            }
        }
        for (int i = 0; i < frase2.length; i++) {
            if (frase2[i].equalsIgnoreCase("0")) {
                siglas2 += "";
            }else{
                siglas2 += frase2[i].charAt(0);
            } 
        }
        return siglas2.toLowerCase().equalsIgnoreCase(siglas.toLowerCase());
    }
}
