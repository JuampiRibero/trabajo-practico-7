/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajo.practico.pkg7;

import java.util.Scanner;

/**
 *
 * @author juamp
 */
public class TrabajoPractico7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Elegí el ejercicio a ejecutar:");
        System.out.println("1. Vehículos");
        System.out.println("2. Figuras geométricas");
        System.out.println("3. Empleados");
        System.out.println("3. Animales");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1 -> Ejercicio1.ejecutar();
            case 2 -> Ejercicio2.ejecutar();
            case 3 -> Ejercicio3.ejecutar();
            case 4 -> Ejercicio4.ejecutar();
            default -> System.out.println("Opción inválida.");
        }
    }
}
