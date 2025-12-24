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
    protected int I;
    protected float P;

    public Polifasico(int P){
        this.P = P;
    }
    public Polifasico(int I, int P){
        this.I = I;
        this.P = P;
    }
    public int getI() {
        return I;
    }

    public void setI(int I) {
        this.I = I;
    }


    public float getP() {
        return P;
    }

    public void setP(int P) {
        this.P = P;
    }
    
    public abstract float calculaCorriente(int P);
}
