/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package debersolid_o;

/**
 *
 * @author USER
 */
public interface CalcularPago {
    public static Pago calcular(int habitacion){
        switch(habitacion){
            case 1:
                return new CalculoStandar();
            case 2:
                return new CalculoSuite();
            case 3:
                return new CalculoPremium();
            case 4:
                return new CalculoFamilliar();
            default:
                throw new IllegalArgumentException("Tipo de empleado no valido");
        }      
    }
}
