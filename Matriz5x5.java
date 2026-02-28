import java.util.Scanner;

public class Matriz5x5 {

    public static void main(String[] args) {

        // Declaración de la matriz 5x5
        int[][] matriz = new int[5][5];

        // Objeto Scanner para ingreso de datos
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== INGRESO DE DATOS PARA LA MATRIZ 5x5 ===");

        // Bucles anidados para llenar la matriz
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print("Ingrese el valor para la posición [" 
                                 + fila + "][" + columna + "]: ");
                matriz[fila][columna] = entrada.nextInt();
            }
        }

        System.out.println("\n=== MATRIZ INGRESADA ===");

        // Bucles anidados para mostrar la matriz en forma de tabla
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print(matriz[fila][columna] + "\t");
            }
            System.out.println(); // Salto de línea después de cada fila
        }

        entrada.close();
    }
}
