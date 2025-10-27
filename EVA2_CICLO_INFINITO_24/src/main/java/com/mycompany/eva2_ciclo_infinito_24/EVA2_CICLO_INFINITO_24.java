/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_ciclo_infinito_24;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_CICLO_INFINITO_24 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);

        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "1234";
        String usuario, contrasena;

        // Ciclo infinito hasta que el usuario ingrese correctamente
        do {
            System.out.println("===== INICIO DE SESIÓN =====");
            System.out.print("Usuario: ");
            usuario = captu.nextLine();
            System.out.print("Contraseña: ");
            contrasena = captu.nextLine();

            if (usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta)) {
                System.out.println("¡Acceso concedido!");
                break; // Rompe el ciclo infinito si las credenciales son correctas
            } else {
                System.out.println("Usuario o contraseña incorrectos. Intenta de nuevo.\n");
            }

        } while (true); // ciclo infinito

        // Una vez dentro del sistema
        int opcion;
        do {
            System.out.println("\n===== SISTEMA PRINCIPAL =====");
            System.out.println("1. Ver perfil");
            System.out.println("2. Configuración");
            System.out.println("3. Salir del sistema");
            System.out.print("Elige una opción: ");
            opcion = captu.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Mostrando perfil del usuario...");
                    break;
                case 2:
                    System.out.println("Abriendo configuración...");
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3); // Repite hasta elegir salir

        System.out.println("Fin del programa.");
        captu.close();
    }
}

