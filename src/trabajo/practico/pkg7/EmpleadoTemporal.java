/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg7;

/**
 *
 * @author juamp
 */
public class EmpleadoTemporal extends Empleado {
    private final double horasTrabajadas;
    private final double valorHora;

    public EmpleadoTemporal(String nombre, double horas, double valorHora) {
        super(nombre);
        this.horasTrabajadas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * valorHora;
    }
}
