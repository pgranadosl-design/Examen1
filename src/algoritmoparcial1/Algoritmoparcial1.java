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
public class Algoritmoparcial1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);
        double suma = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Ingrese la nota " + i + ": ");
            double nota = sc.nextDouble();
            suma += nota;
        }
        double promedio = suma / 10;
        System.out.println("Promedio: " + promedio);
        if (promedio > 7) {
            System.out.println("PROMOCIONADO");
        } else if (promedio >= 4) {
            System.out.println("REGULAR");
        } else {
            System.out.println("REPROBADO");
        }
    }
    
}
