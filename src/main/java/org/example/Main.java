package org.example;
/**
 * @NOMBRE: Julian Garcia Galeano
 * @FECHA: 22/10/2024
 * @DESCRPCION: ejercicio 1: calcular altura por bloques
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Leer la cantidad de bloques disponibles
        System.out.print("Ingrese la cantidad de bloques: ");
        int bloquesTotales = scanner.nextInt();

        // Calcular la altura de la pirámide
        int altura = calcularAltura(bloquesTotales);

        // Mostrar el resultado
        System.out.println("La altura de la pirámide es: "+ altura);
    }

    public static int calcularAltura(int bloquesTotales) {
        int altura = 0;
        int bloquesUsados = 0;

        // Mientras haya suficientes bloques para construir la siguiente capa
        while (bloquesUsados + (altura + 1) <= bloquesTotales) {
            altura++;
            bloquesUsados += altura;
        }

        return altura;
    }
}