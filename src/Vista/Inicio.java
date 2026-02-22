/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Controlador.ControladorPersonas;
import java.util.Scanner;

/**
 *
 * @author Doqq777
 */
public class Inicio {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int option;
        do {
            
            
            

            option = ControladorPersonas.menu();

            switch (option) {
                case 1:
                    ControladorPersonas.darAlta();
                    break;
                case 2:
                    ControladorPersonas.darBaja();
                    break;
                case 3:
                    ControladorPersonas.modificar();
                    break;
                case 4:
                    ControladorPersonas.mostrar();
                    break;
                case 5:
                    ControladorPersonas.buscar();
                    break;
                case 6:
                    ControladorPersonas.mostrarTodo();
                    break;
                case 7:
                    System.out.println("BYE");
                    break;
                default:
                    System.out.println("Default: Eleccion no disponible.");

            }
        } while (option != 7);

    }
}
