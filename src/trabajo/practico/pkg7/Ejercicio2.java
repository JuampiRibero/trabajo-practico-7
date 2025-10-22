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
public class Ejercicio2 {
    public static void ejecutar() {
        ArrayList<Figura> figuras = new ArrayList<>();
        
        figuras.add(new Circulo(5));
        figuras.add(new Rectangulo(4, 6));
        
        for (Figura f : figuras) {
            f.mostrarArea();
        }
    }
}
