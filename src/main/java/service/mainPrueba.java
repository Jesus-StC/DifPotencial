/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.Trifasico;

/**
 *
 * @author USUARIO
 */
public class mainPrueba {
    
    public static void main(String[] args){
        int i = 0, v=380, p=5400;
        int l = 100, cond = 56000000; 
        float s = (float) 0.000025;
        Trifasico tri = new Trifasico(i,p);
        double t = tri.calculaCorriente(p);
        System.out.println(t);
        double ca = tri.calculaCaidaTension(p, l, s, cond);
        System.out.println(ca);
    }
}
