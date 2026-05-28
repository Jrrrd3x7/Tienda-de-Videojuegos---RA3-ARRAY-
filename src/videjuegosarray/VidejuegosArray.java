/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package videjuegosarray;

import java.util.Scanner;

/**
 *
 * @author Doqq777
 */
public class VidejuegosArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Juegos en el almacen: ");
        int almacen = sc.nextInt();
        String[] juegos = new String[almacen];
        int option;
        do {
            System.out.println("Elige una opcion: ");
            System.out.println("1- Añadir Juego");
            System.out.println("2- Buscar Juego");
            System.out.println("3- Mostrar Juegos");
            System.out.println("4- Salir");
            option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    añadirJuego(juegos, sc);
                    break;
                case 2:
                    buscarJuego(juegos, sc);
                    break;
                case 3:
                    mostrarJuegos(juegos);
                    break;
                case 4:
                    System.out.println("BYE BYE");
                    break;
                default:
                    System.out.println("Eleccion incorrecta");
            }
        } while (option != 4);

    }

    public static void añadirJuego(String[] juegos, Scanner sc) {
        System.out.println("Juego a añadir: ");
        String nombre = sc.nextLine();
        for (int i = 0; i < juegos.length; i++) {
            if (juegos[i] != null && juegos[i].equalsIgnoreCase(nombre)) {
                System.out.println("El juego ya existe!!");
                return;
            }
        }
        System.out.println("Indice: ");
        int indice = sc.nextInt();
        indice = indice - 1;
        if (indice < 0 || indice >= juegos.length) {
            System.out.println("Indice incorrecto!!");
        } else if (juegos[indice] != null) {
            System.out.println("El indice ya esta ocupado!");
        } else {
            System.out.println("Juego añadido!");
            juegos[indice] = nombre;
        }
    }

    public static void buscarJuego(String[] juegos, Scanner sc) {
        System.out.println("Juego a buscar: ");
        String nombre = sc.nextLine();
        int posicion = -1;
        for (int i = 0; i < juegos.length; i++) {
            if (juegos[i] != null || juegos[i].equalsIgnoreCase(nombre)) {
                posicion = i;
            }
        }
        if (posicion != -1) {
            System.out.println("(M)odificar o (E)liminar");
            String option = sc.nextLine();
            if (option.equalsIgnoreCase("M")) {
                System.out.println("Modificar nombre de: " + nombre);
                String nuevoNombre = sc.nextLine();
                juegos[posicion] = nuevoNombre;
                System.out.println("Nombre de: " + nombre + " modificado a: " + nuevoNombre);
            } else if (option.equalsIgnoreCase("E")) {
                juegos[posicion] = null;

            } else {
                System.out.println("Opcion incorrecta");
            }
        } else {
            System.out.println("Posicion no disponible");
        }
    }

    public static void mostrarJuegos(String[] juegos) {
        for (int i = 0; i < juegos.length; i++) {
            if (juegos[i] != null) {
                System.out.println((i + 1) + ": " + juegos[i] + ", ");
            }
        }
    }

}
