/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package debersolid_s;

/**
 *
 * @author USER
 */
public class DeberSOLID_S {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Usuario usuario = new Usuario();
        GuardarUsuario guardar = new GuardarUsuario();
        CalcularPago cp = new CalcularPago();
        MostrarDatos md = new MostrarDatos();
        usuario.ingresarUsuario();
        guardar.guardar();
        cp.calcular(usuario);
        md.mostrar(usuario);
        
    }
    
}
