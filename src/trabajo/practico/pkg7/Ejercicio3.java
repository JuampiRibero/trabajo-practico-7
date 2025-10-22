/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg7;

import java.util.ArrayList;

/**
 *
 * @author juamp
 */
public class Ejercicio3 {
    public static void ejecutar() {
        ArrayList<Empleado> empleados = new ArrayList<>();
        
        empleados.add(new EmpleadoPlanta("Ana", 50000));
        empleados.add(new EmpleadoTemporal("Luis", 120, 2000));

        for (Empleado e : empleados) {
            e.mostrarSueldo();
            if (e instanceof EmpleadoPlanta) {
                System.out.println("Es empleado de planta");
            } else {
                System.out.println("Es empleado temporal");
            }
        }
    }
}
