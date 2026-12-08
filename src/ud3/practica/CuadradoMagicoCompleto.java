package ud3.practica;

public class CuadradoMagicoCompleto {
    public static void main(String[] args) {
        int matriz[][] = { { 1, 2 },
                { 1, 2 }
        };
        System.out.println(esCuadradoMagico(matriz));
    }

    static boolean esCuadradoMagico(int[][] matriz) {
        int[] fila = new int[matriz.length];
        int[] columna = new int[matriz[0].length];
        int contFila = 0;
        int contColumna = 0;
        int dD = 0;
        int dI = 0;
        boolean columnasIguales = true;
        boolean filaIguales = true;
        boolean general = false;

        // cuento columnas
        for (int i = 0; i < matriz[0].length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                contColumna++;
            }
            columna[i] = contColumna;
            contColumna = 0;
        }
        // compruebo que sean iguales
        for (int k = 0; k < columna.length; k++) {
            if (columna[k] != columna.length) {
                columnasIguales = false;
            }
        }

        // cuento filas
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                contFila++;
            }
            fila[i] = contFila;
            contFila = 0;
        }
        // compruebo que sean iguales
        for (int k = 0; k < fila.length; k++) {
            if (fila[k] != matriz.length) {
                filaIguales = false;
            }
        }

        // diagonales
        int[] diagonalD = new int[Math.min(matriz.length, matriz[0].length)];
        int[] diagonalI = new int[diagonalD.length];

        // compruebo las diagonales

        // diagonal izquierda-derecha
        for (int i = 0; i < diagonalI.length; i++) {
            if (i < matriz[i].length) {
                diagonalI[i] = matriz[i][i];
                dI++;
            }
        }
        // diagonal derecha-izquierda
        for (int i = 0; i < diagonalD.length; i++) {
            int col = diagonalD.length - i - 1;
            if (col < matriz[i].length) {
                diagonalD[i] = matriz[i][col];
                dD++;
            }
        }

        if (dD == matriz.length && dI == matriz.length && columnasIguales && filaIguales) {
            general = true;
        }

        return general;
    }
}
