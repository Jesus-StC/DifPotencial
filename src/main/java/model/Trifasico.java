/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
/**
 *
 * @author USUARIO
 */
public class Trifasico extends Polifasico{
    double L; // Longitud de la línea
    double Secc; // Seccion del cable
    
    public Trifasico(double P){
        super(P);
    }
    public Trifasico(double I, double P){
        super(I,P);
    }

    @Override
    public double calculaCorriente(double P) {
        double I;
        I = (P/(Math.sqrt(3)*Constante.VTrif*Constante.cosphi));
        return I;
    }

    public double calculaCaidaTension(double P, double L, double Secc, double conduct) {
        double DV;
        DV = ((Math.sqrt(3)*L*calculaCorriente(P)*Constante.cosphi)/(Secc*conduct));
        return DV;
    }

}