package ud3.matrices;

public class E0512 {
    public static void main(String[] args) {
        int[][] t = new int[5][5];
        int contFila = 0;

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = 10 * i + j;
            }
        }

        for (int j = 0; j < t[0].length; j++) {
            System.out.print("col " + j + " ");
        }
        System.out.println();

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                if (i == 0) {
                    System.out.print(t[i][j] + "     ");
                } else {
                    System.out.print(t[i][j] + "    ");
                }
            }

            contFila++;
            System.out.println("Fila " + contFila);
        }
    }
}
