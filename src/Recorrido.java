import java.util.Scanner;

public class Recorrido {
    public static boolean esPrimer(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- VARIABLES (adaptar según problema) ---
        int suma = 0;
        int max = -1; // para buscar máximo
        boolean hayAlguno = false;

        String token = sc.next();

        while (!token.equals(".")) {
            int x = Integer.parseInt(token);

            // --- TRATAR ELEMENTO (adaptar según problema) ---
            // Ejemplo: sumar primos + guardar el mayor
            if (esPrimer(x)) {
                suma += x;
                if (x > max) {
                    max = x;
                    hayAlguno = true;
                }
            }

            token = sc.next();
        }

        // --- SALIDA (adaptar según problema) ---
        System.out.println(suma);
        if (hayAlguno)
            System.out.println(max);
        else
            System.out.println("NO");

        sc.close();
    }
}

/*
 * Problema 1 — Primers en seqüència
 * Escriviu un
 * programa que
 * llegeixi una seqüència d'enters positius
 * acabada amb
 * un punt".".
 * El programa
 * ha de
 * trobar el
 * primer més
 * gran de
 * la seqüència
 * i la
 * suma de
 * tots els primers
 */