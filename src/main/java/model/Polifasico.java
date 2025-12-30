/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author USUARIO
 */
public abstract class Polifasico {
    protected double I; // Corriente
    protected double P; // Potencia

    public Polifasico(double P){
        this.P = P;
    }
    public Polifasico(double I, double P){
        this.I = I;
        this.P = P;
    }
    public double getI() {
        return I;
    }

    public void setI(double I) {
        this.I = I;
    }


    public double getP() {
        return P;
    }

    public void setP(double P) {
        this.P = P;
    }
    
    public abstract double calculaCorriente(double P);
    
    public double corregirConductividad(double conduct20, int tempOperacion){
        double alphaCobre = 0.00393;
        return conduct20 / (1 + alphaCobre*(tempOperacion - 20));
    }
}
