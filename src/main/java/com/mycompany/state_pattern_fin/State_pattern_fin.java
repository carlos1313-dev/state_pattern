/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.state_pattern_fin;
import com.mycompany.state_pattern_fin.Estado.ReproductorMusica;
import java.util.Scanner;

/**
 *
 * @author sangr
 */
/**
 * Clase cliente que demuestra el funcionamiento del patrón State
 * aplicado al reproductor de música.
 *
 * El cliente interactúa únicamente con el contexto ({@link ReproductorMusica})
 * y nunca con los estados concretos directamente.
 */

public class State_pattern_fin {
    public static void main(String[] args) {
        ReproductorMusica mp3 = new ReproductorMusica();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("========================================");
        System.out.println("       REPRODUCTOR DE MUSICA");
        System.out.println("========================================");

        do {
            printMenu();
            System.out.print("Seleccione una opcion: ");

            // Validar que la entrada sea un entero
            if (!scanner.hasNextInt()) {
                System.out.println("[!] Entrada invalida. Ingrese un numero del 1 al 5.");
                scanner.nextLine(); // limpiar buffer
                opcion = -1;
                continue;
            }

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar salto de linea residual
            System.out.println("----------------------------------------");

            switch (opcion) {
                case 1:
                    mp3.play();
                    break;
                case 2:
                    mp3.pause();
                    break;
                case 3:
                    mp3.stop();
                    break;
                case 4:
                    mp3.next();
                    break;
                case 5:
                    System.out.println("Saliendo del reproductor. Hasta luego.");
                    break;
                default:
                    System.out.println("[!] Opcion no valida. Elija entre 1 y 5.");
            }

            System.out.println("----------------------------------------");

        } while (opcion != 5);

        scanner.close();
    }

    /**
     * Imprime el menu de opciones disponibles para el usuario.
     * Separado en su propio metodo para mantener el main limpio (SRP).
     */
    private static void printMenu() {
        System.out.println();
        System.out.println("  [1] Play");
        System.out.println("  [2] Pause");
        System.out.println("  [3] Stop");
        System.out.println("  [4] Next");
        System.out.println("  [5] Salir");
        System.out.println();
    }
}