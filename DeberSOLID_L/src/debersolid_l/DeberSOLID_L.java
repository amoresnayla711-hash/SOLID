/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package debersolid_l;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class DeberSOLID_L {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Usuario usuario = null;
        boolean salir = false;
        do {
            System.out.println("=====MENU=====");
            System.out.println("1. STANDAR");
            System.out.println("2. SUITE");
            System.out.println("3. PREMIUM");
            System.out.println("4. FAMILIAR");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            switch(op) {
                case 1:
                    usuario = new CalculoStandar();
                    break;
                case 2:
                    usuario = new CalculoSuite(); 
                    break;
                case 3:
                    usuario = new CalculoPremium(); 
                    break;
                case 4:
                    usuario = new CalculoFamiliar(); 
                    break;
                case 5: 
                    System.out.println("Saliendo...");
                    salir = true;
                    break;
                default: 
                    System.out.println("Opción no valida!");
                    continue;
            }
            if (!salir && usuario != null) {
                usuario.ingresarUsuario();
                if(usuario instanceof ICalcularPago cp) {
                    double total = cp.calcularPago();
                    System.out.println("Salario: $" + total);
                }
                if(usuario instanceof IGuardarBD bd) {
                    bd.guardarBD();
                }
                if(usuario instanceof IMostrarDatos md) {
                    md.mostrarDatos();
                }
            }
        } while (!salir);
        sc.close();
    }
    
}
