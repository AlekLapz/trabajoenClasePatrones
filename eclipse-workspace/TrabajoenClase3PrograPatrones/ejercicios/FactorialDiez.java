package ejercicios;

public class FactorialDiez {

    public static void ejecutar() {
        int factorial = 1;

        for (int i = 1; i <= 10; i++) {
            factorial = factorial * i;
            System.out.println(i + " -> " + factorial);
        }
    }
}
