package ejercicios;

public class NumerosAlCuadrado {

    public static void ejecutar() {
        int resultado;

        System.out.println("Lista de números de 1 a 1000 al cuadrado");

        for (int i = 1; i <= 1000; i++) {
            resultado = i * i;
            System.out.println(i + " = " + resultado);
        }
    }
}
