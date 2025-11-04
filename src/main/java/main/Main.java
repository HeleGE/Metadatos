package main;

import conexion.DatabaseConnection;
import gestores.GestorMigracion;
import gestores.GestorBBDD;
import modelo.Juego;
import java.io.File;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String original = "gamecube.sqlite";
        String destino = "playstation2.sqlite";

        File f = new File(destino);
        if (!f.exists()) {
            try { f.createNewFile(); } catch (Exception e) { e.printStackTrace(); }
        }

        Connection con = DatabaseConnection.getConnection(original);
        Connection conNueva = DatabaseConnection.getConnection(destino);

        if (con == null || conNueva == null) {
            System.out.println("Error: no se pudo conectar a la base de datos.");
            return;
        }

        GestorMigracion gm = new GestorMigracion();
        GestorBBDD gb = new GestorBBDD(con);
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n=====================================");
            System.out.println("          MENU BASE DE DATOS");
            System.out.println("=====================================");
            System.out.println("1. Migrar base de datos");
            System.out.println("2. Insertar un juego nuevo");
            System.out.println("3. Modificar un juego existente");
            System.out.println("4. Mostrar juegos por compañía");
            System.out.println("0. Salir");
            System.out.print("\nSelecciona una opción: ");
            op = sc.nextInt(); sc.nextLine();
            System.out.println("-------------------------------------");

            switch (op) {
                case 1:
                    System.out.println("Migrando base de datos...");
                    gm.crearTablas(con, conNueva);
                    gm.pasarDatos(con, conNueva);
                    System.out.println("Migración completada. Nueva base creada: playstation2.sqlite");
                    break;

                case 2:
                    System.out.println("Insertar nuevo juego:");
                    System.out.print("Título: ");
                    String t = sc.nextLine();
                    System.out.print("Desarrollador: ");
                    String d = sc.nextLine();
                    System.out.print("Publicador: ");
                    String p = sc.nextLine();
                    System.out.print("Europa (PAL): ");
                    String e = sc.nextLine();
                    System.out.print("Japón: ");
                    String j = sc.nextLine();
                    System.out.print("Norteamérica: ");
                    String n = sc.nextLine();
                    gb.insertarJuego(new Juego(t, d, p, e, j, n));
                    System.out.println("Operación completada (o cancelada por rollback).");
                    break;

                case 3:
                    System.out.println("Modificar juego existente:");
                    System.out.print("ID del juego: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: ");
                    String t2 = sc.nextLine();
                    System.out.print("Desarrollador: ");
                    String d2 = sc.nextLine();
                    System.out.print("Publicador: ");
                    String p2 = sc.nextLine();
                    System.out.print("Europa (PAL): ");
                    String e2 = sc.nextLine();
                    System.out.print("Japón: ");
                    String j2 = sc.nextLine();
                    System.out.print("Norteamérica: ");
                    String n2 = sc.nextLine();
                    gb.modificarJuego(new Juego(id, t2, d2, p2, e2, j2, n2));
                    System.out.println("Operación completada (o cancelada por rollback).");
                    break;

                case 4:
                    System.out.println("Listado de juegos por compañía:");
                    gb.juegosPorCompañía();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        } while (op != 0);
    }
}
