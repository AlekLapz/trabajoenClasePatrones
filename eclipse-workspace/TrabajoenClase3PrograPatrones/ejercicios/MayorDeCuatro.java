package ejercicios;

import java.util.Scanner;

public class MayorDeCuatro {

    public static void ejecutar(Scanner entrada) {
        int num1, num2, num3, num4;
        int mayor;

        System.out.print("Digite el primer número: ");
        num1 = entrada.nextInt();

        System.out.print("Digite el segundo número: ");
        num2 = entrada.nextInt();

        System.out.print("Digite el tercer número: ");
        num3 = entrada.nextInt();

        System.out.print("Digite el cuarto número: ");
        num4 = entrada.nextInt();

        mayor = num1;

        if (num2 > mayor) {
            mayor = num2;
        }

        if (num3 > mayor) {
            mayor = num3;
        }

        if (num4 > mayor) {
            mayor = num4;
        }

        System.out.println("El número mayor es: " + mayor);
    }
}
