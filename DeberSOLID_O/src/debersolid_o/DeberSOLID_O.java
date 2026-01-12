/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package debersolid_o;

/**
 *
 * @author USER
 */
public class DeberSOLID_O {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Usuario usuario = new Usuario();
        MostrarDatos md = new MostrarDatos();
        usuario.ingresarUsuario();
        md.mostrar(usuario);
    }
    
}
