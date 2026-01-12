/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package debersolid_d;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class DeberSOLID_D {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);
        System.out.println("=====MENU=====");
        System.out.println("1. STANDAR");
        System.out.println("2. SUITE");
        System.out.println("3. PREMIUM");
        System.out.println("4. FAMILIAR");
        System.out.println("5. Salir");
        System.out.print("Ingrese la opcion:");
        int op = sc.nextInt();
        sc.nextLine();
        Usuario usuario = null;
        switch(op){
            case 1: usuario = new CalculoStandar();break;
            case 2: usuario = new CalculoSuite();break;
            case 3: usuario = new CalculoPremium();break;
            case 4: usuario = new CalculoFamiliar();break;
            case 5: break;
            default: System.out.println("Opción Inválida");
        }       
        GuardarUsuario guardar = new GuardarMongo();
        UsuarioService service = new UsuarioService(guardar);
        service.procesarUsuario(usuario);
    }
    }
    

