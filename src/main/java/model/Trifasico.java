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
    float L;
    float Secc;
    
    public Trifasico(int P){
        super(P);
    }
    public Trifasico(int I, int P){
        super(I,P);
    }

    @Override
    public float calculaCorriente(int P) {
        float I;
        I = (float) (P/(Constante.VTrif*Constante.cosphi));
        return I;
    }

    public float calculaCaidaTension(int P, float L, float Secc, int conduct) {
        float DV;
        DV = (float) ((Math.sqrt(3)*L*calculaCorriente(P)*Constante.cosphi)/(Secc*conduct));
        return DV;
    }

}
