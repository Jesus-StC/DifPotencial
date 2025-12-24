/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.JOptionPane;
import javax.swing.text.JTextComponent;

/**
 *
 * @author USUARIO
 */
public class SwingValidator {
    public boolean isPresent(JTextComponent c, String fieldName){
	if (c.getText().length() == 0) {
        	showMessage(c, fieldName + " es un campo requerido.");
		c.requestFocusInWindow() ;
		return false;
	}
	return true;
    }
    public boolean isInteger(JTextComponent c, String fieldName){
	try{
        	int i = Integer.parseInt(c.getText());
		return true;
	} catch (NumberFormatException e){
		showMessage(c, fieldName + " debe ser entero.");
		c.requestFocusInWindow() ;
		return false;
	}
    }
    public boolean isFloat(JTextComponent c, String fieldName) {
	try{
		float f = Float.parseFloat(c.getText());
		return true;
	} catch (NumberFormatException e){
		showMessage(c, fieldName + " debe ser un número válido.");
		c.requestFocusInWindow() ;
		return false;
	}
    }
    private void showMessage(JTextComponent c, String message){
		JOptionPane.showMessageDialog(c, message);
    }
}
