/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package debersolid_l;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class CalculoFamiliar extends Usuario implements ICalcularPago, IGuardarBD, IMostrarDatos, IExclusividades{
       
    @Override
    public void ingresarUsuario() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=====Registro de Datos=====");
        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese la cedula: ");
        cedula = sc.nextLine();
        System.out.print("Ingrese el telefono: ");
        telefono = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese la direccion: ");
        direccion = sc.nextLine();
        System.out.print("Ingrese el dias de estadia: ");
        dias = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public double calcularPago() {
        return dias * 180;
    }

    @Override
    public void guardarBD() {
        System.out.println("\nGUARDANDO EN LA BASE DE DATOS....\n");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("=====DATOS=====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cedula: " + cedula);
        System.out.println("Telefono: " + telefono);
        System.out.println("Direccion: " + direccion);
        System.out.println("Dias de estadia: " + dias);
        System.out.println("Pago : $" + calcularPago());
        exclusividades();
        
    }   

    @Override
    public void exclusividades() {
        System.out.println("Esta habitacion incluye: \n Terraza privada\n Acceso al Club infantil\n");
    }  
}
