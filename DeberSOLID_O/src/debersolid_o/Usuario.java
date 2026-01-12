/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package debersolid_o;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Usuario {
    private String nombre;
    private String cedula;
    private int telefono;
    private String direccion;
    private int dias;
    private int habitacion;
    Scanner sc = new Scanner(System.in);

    public Usuario() {
    }

    public Usuario(String nombre, String cedula, int telefono, String direccion, int dias, int habitacion) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.direccion = direccion;
        this.dias = dias;
        this.habitacion = habitacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public int getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(int habitacion) {
        this.habitacion = habitacion;
    }
    
    
    public void ingresarUsuario(){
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
        System.out.print("Ingrese el tipo de habitacion \n(1. STANDAR/2. SUITE/3. PREMIUM/4. FAMILIAR): ");
        habitacion = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el dias de estadia: ");
        dias = sc.nextInt();
        sc.nextLine();
        
    }
    
    
}
