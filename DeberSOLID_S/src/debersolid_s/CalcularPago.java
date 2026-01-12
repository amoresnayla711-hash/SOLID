/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package debersolid_s;

/**
 *
 * @author USER
 */
public class CalcularPago {
    public double calcular(Usuario usuario){
        switch(usuario.getHabitacion()){
            case "STANDAR":
                return usuario.getDias()*100;
             case "SUITE":
                return usuario.getDias()*200;
            case "PREMIUM":
                return usuario.getDias()*150;
            case "FAMILIAR":
                return usuario.getDias()*180;
            default:
                return 0;
        }      
    }
}
