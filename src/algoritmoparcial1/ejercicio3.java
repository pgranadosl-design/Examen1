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
public class ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de empleados: ");
        int n = sc.nextInt();

        int contador100a300 = 0;
        int contadorMas300 = 0;
        double totalSueldos = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("Ingrese el sueldo del empleado " + i + ":");
            double sueldo = sc.nextDouble();
            if (sueldo < 100 || sueldo > 500) {
                System.out.println("El sueldo debe estar entre Q100 y Q500.");
                i--; 
            }
            totalSueldos += sueldo;
            if (sueldo <= 300) {
                contador100a300++;
            } else {
                contadorMas300++;
            }
        }
        System.out.println("Cantidad de empleados que cobran entre Q100 y Q300: " + contador100a300);
        System.out.println("Cantidad de empleados que cobran más de Q300: " + contadorMas300);
        System.out.println("Gasto total en sueldos: Q" + totalSueldos);

    }
}
