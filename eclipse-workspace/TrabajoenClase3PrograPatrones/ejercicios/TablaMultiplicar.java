package ejercicios;

import java.util.Scanner;

public class TablaMultiplicar {

    public static void ejecutar(Scanner entrada) {
        int resultado;

        System.out.println("Digite el número que desea para visualizar su tabla de multiplicación:");
        int num = entrada.nextInt();

        for (int i = 0; i <= 10; i++) {
            resultado = num * i;
            System.out.println(num + " x " + i + " = " + resultado);
        }
    }
}
