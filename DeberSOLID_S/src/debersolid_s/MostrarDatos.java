/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package debersolid_s;

/**
 *
 * @author USER
 */
public class MostrarDatos {
    public void mostrar(Usuario usuario){
        CalcularPago pago = new CalcularPago();
        System.out.println("*******DATOS*******");
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Cedula: " + usuario.getCedula());
        System.out.println("Telefono: " + usuario.getTelefono());
        System.out.println("Direccion: " + usuario.getDireccion());
        System.out.println("Habitacion: " + usuario.getHabitacion());
        System.out.println("Dias de estadia: " + usuario.getDias());
        System.out.println("Pago : $" + pago.calcular(usuario));
    }
}
