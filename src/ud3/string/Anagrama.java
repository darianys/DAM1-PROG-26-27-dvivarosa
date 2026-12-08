package ud3.string;

public class Anagrama {
    public static void main(String[] args) {
        String palabra1 = "ab";
        String palabra2 = "aa";
        System.out.println(sonAnagrama(palabra1, palabra2));

    }

    public static boolean sonAnagrama(String palabra1, String palabra2) {
        int contTrue = 0;

        if (palabra2.isEmpty() || palabra1.length() != palabra2.length()) {
            return false;
        }

        char[] p2A = palabra2.toCharArray();
        for (int i = 0; i < palabra1.length(); i++) {
            char p1 = palabra1.charAt(i);
            for (int j = 0; j < palabra2.length(); j++) {
                char p2 = palabra2.charAt(j);
                if (p2A[j] != '\0' && String.valueOf(p1).equalsIgnoreCase(String.valueOf(p2))) {
                    contTrue++;
                    p2A[j] = '\0';
                    break;
                }
            }
        }

        return contTrue == palabra1.length();
    }
}
