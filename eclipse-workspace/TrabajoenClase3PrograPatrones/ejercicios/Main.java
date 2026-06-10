package ejercicios;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int opcion;

        do {
            System.out.println();
            System.out.println("Lista de Ejercicios");
           
            System.out.println("1. Números del 1 al 1000 al cuadrado");
            System.out.println("2. Tabla de multiplicar");
            System.out.println("3. Factorial del 1 al 10");
            System.out.println("4. Sumatoria de tres números");
            System.out.println("5. Mayor de cuatro números");
            System.out.println("6. Saber si un número es suma de los otros dos");
            System.out.println("0. Salir");
            System.out.print("Digite una opción: ");

            opcion = entrada.nextInt();

            switch (opcion) {
            case 1:
                NumerosAlCuadrado.ejecutar();
                break;

            case 2:
                TablaMultiplicar.ejecutar(entrada);
                break;

            case 3:
                FactorialDiez.ejecutar();
                break;

            case 4:
                SumatoriaTresNumeros.ejecutar(entrada);
                break;

            case 5:
                MayorDeCuatro.ejecutar(entrada);
                break;

            case 6:
                SumaDeDosNumeros.ejecutar(entrada);
                break;

            case 0:
                System.out.println("Programa finalizado.");
                break;

            default:
                System.out.println("Opción inválida.");
                break;
        }

        } while (opcion != 0);

        entrada.close();
    }
}
