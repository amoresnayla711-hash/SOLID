/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package debersolid_d;

/**
 *
 * @author USER
 */
public class UsuarioService {
     private GuardarUsuario guardarUsuario;
    public UsuarioService(GuardarUsuario guardarUsuario){
        this.guardarUsuario = guardarUsuario;
    }   
    public void procesarUsuario(Usuario usuario){
        usuario.ingresarUsuario();
        
        if (usuario instanceof MostrarDatos){
            ((MostrarDatos) usuario).mostrar();
        }
        guardarUsuario.guardar(usuario);
    }
}
