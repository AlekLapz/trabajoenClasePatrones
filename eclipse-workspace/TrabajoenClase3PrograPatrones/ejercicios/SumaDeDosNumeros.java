package ejercicios;

import java.util.Scanner;

public class SumaDeDosNumeros {

    public static void ejecutar(Scanner entrada) {
        int num1, num2, num3;

        System.out.print("Digite el primer número: ");
        num1 = entrada.nextInt();

        System.out.print("Digite el segundo número: ");
        num2 = entrada.nextInt();

        System.out.print("Digite el tercer número: ");
        num3 = entrada.nextInt();

        if (num1 == num2 + num3) {
            System.out.println("El número " + num1 + " es la suma de " + num2 + " + " + num3);
        } else if (num2 == num1 + num3) {
            System.out.println("El número " + num2 + " es la suma de " + num1 + " + " + num3);
        } else if (num3 == num1 + num2) {
            System.out.println("El número " + num3 + " es la suma de " + num1 + " + " + num2);
        } else {
            System.out.println("Ningún número es la suma de los otros dos.");
        }
    }
}
