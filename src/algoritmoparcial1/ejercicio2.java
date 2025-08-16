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
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número (1 o 2): ");
        int opcion = sc.nextInt();
        if (opcion == 1) {
            sc.nextLine(); 
            System.out.println("Ingrese su nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese su edad: ");
            int edad = sc.nextInt();
            System.out.println("Nombre: " + nombre + " - Edad: " + edad);
        } else if (opcion == 2) {
            System.out.println("Ingrese el valor del producto: ");
            double valor = sc.nextDouble();
            double descuento = valor * 0.30;
            double valorFinal = valor - descuento;
            System.out.println("EL valor con 30% de descuento es: " + valorFinal);
        } else {
            System.out.println("Número inválido.");
        }

    }
    
}
