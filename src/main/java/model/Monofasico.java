/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author USUARIO
 */
public class Monofasico extends Polifasico{
    double L; // Longitud del cable
    double Secc; // Seccion del cable
    
    public Monofasico(double P){
        super(P);
    }
    
    public Monofasico(double I, double P){
        super(I,P);
    }
    
    

    @Override
    public double calculaCorriente(double P) {
        double I;
        I = (P/(Constante.VMon*Constante.cosphi));
        return I;
    }
    
    public double calculaCaidaTension(double P, double L, double Secc, double conduct) {
        double DV;
        DV = ((2*L*calculaCorriente(P)*Constante.cosphi)/(Secc*conduct));
        return DV;
    }
}