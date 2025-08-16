/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package algoritmoparcial1;

import java.util.Scanner;

/**
 *
 * @author Paul Granados
 */
public class ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el costo del medicamento: Q");
        double precio = sc.nextDouble();
        double descuento = precio * 0.10;
        double precioFinal = precio - descuento;
        System.out.println("Descuento aplicado: Q" + descuento);
        System.out.println("Precio final a pagar: Q" + precioFinal);
    }
}


