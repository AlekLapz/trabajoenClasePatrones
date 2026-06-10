package ejercicios;

import java.util.Scanner;

public class SumatoriaTresNumeros {

    public static void ejecutar(Scanner entrada) {
        int num1, num2, num3;
        int sumatoria1 = 0;
        int sumatoria2 = 0;
        int sumatoria3 = 0;
        int resultadoFinal;

        System.out.print("Digite el primer número: ");
        num1 = entrada.nextInt();

        System.out.print("Digite el segundo número: ");
        num2 = entrada.nextInt();

        System.out.print("Digite el tercer número: ");
        num3 = entrada.nextInt();

        for (int i = 1; i <= num1; i++) {
            sumatoria1 = sumatoria1 + i;
        }

        for (int i = 1; i <= num2; i++) {
            sumatoria2 = sumatoria2 + i;
        }

        for (int i = 1; i <= num3; i++) {
            sumatoria3 = sumatoria3 + i;
        }

        resultadoFinal = sumatoria1 + sumatoria2 + sumatoria3;

        System.out.println();
        System.out.println("La sumatoria del primer número es: " + sumatoria1);
        System.out.println("La sumatoria del segundo número es: " + sumatoria2);
        System.out.println("La sumatoria del tercer número es: " + sumatoria3);
        System.out.println("La suma de las tres sumatorias es: " + resultadoFinal);
    }
}
