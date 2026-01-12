/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package debersolid_o;

/**
 *
 * @author USER
 */
public class CalculoFamilliar implements Pago{

    @Override
    public double calcularPago(Usuario usuario) {
        return usuario.getDias()*180;
    }
    
}
