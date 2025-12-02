/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sjjm.seccion07;

/**
 *
 * @author sebai
 */
public class Seccion07 {

     public static void main(String[] args) {
       Forma triangle = new Forma(3, false);
        Forma square = new Forma(4, true);

        System.out.println("Triangulo: lados = " + triangle.getNumSides() + "regular = " + triangle.isRegular());
        
        square.setNumSides(5);
        System.out.println("Cuadrado: lados = " + square.getNumSides() + "regular = " + square.isRegular());
    }
}
