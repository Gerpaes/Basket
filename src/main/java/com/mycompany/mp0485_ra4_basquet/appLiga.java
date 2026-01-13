/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mp0485_ra4_basquet;

import java.util.ArrayList;
import com.mycompany.pruebas.numbers_between1;
import java.util.Scanner;

/**
 *
 * @author perut
 */
public class appLiga {

    static ArrayList<Jugador> jugador = new ArrayList<>();

    public static void main(String[] args) {
        newPlayer();
        int opc;
//        iniciarReloj(pokedex);
        do {
//            mostrarpokedex(pokedex);
            opc = menu();
            switch (opc) {
                case 1:
                    appLiga.consultPlayer();
                    break;
                case 2:
                    appLiga.totalPoints();
                    break;
                case 3:
                    appLiga.addpuntos();
                    break;
                case 4:
                    appLiga.topscore();
                    break;

                case 5:
//                     salir;
                    break;

                default:
                    System.out.println("Numero erroneo");
                    break;
            }

        } while (opc != 5);
    }

    public static int menu() {
        System.out.println("Bienvenido a la Liga ");
        System.out.println("1.Consultar jugador: ");
        System.out.println("2.Total puntos: ");
        System.out.println("3.Ingresar puntaje: ");
        System.out.println("4.Mayor anatador: ");
        System.out.println("5.salir ");

        return numbers_between1.askForNumberBetween(0, 5, "Elige una opción (0-5):");
    }

    public static void newPlayer() {
        jugador.add(new Jugador("Jhon", 30, 15, new int[]{20, 30, 40, 15}));
        jugador.add(new Jugador("Adrian", 30, 20, new int[]{15, 5, 7, 1}));
        jugador.add(new Jugador("Jhosep", 30, 19, new int[]{9, 20, 10, 15}));

    }

    private static void consultPlayer() {
        System.out.println("Sobre que jugador desea información?");
        Scanner scn = new Scanner(System.in);
        String name = scn.nextLine();
        Jugador encontrado = findPlayer(name);

        if (encontrado == null) {
            System.out.println("El jugador no existe");
        } else {
            System.out.println(encontrado);
        }
    }

    private static void totalPoints() {
        System.out.println("Sobre que jugador desea información?");
        Scanner scn = new Scanner(System.in);
        String name = scn.nextLine();
        Jugador encontrado = findPlayer(name);

        if (encontrado == null) {
            System.out.println("El jugador no existe");
        } else {
            System.out.println("El jugador " + encontrado.getNombre() + " anoto: " + encontrado.getPuntosTotales() + " puntos en los 5 partidos");
        }
    }

    private static void addpuntos() {
        System.out.println("Sobre que jugador desea información?");
        Scanner scn = new Scanner(System.in);
        String name = scn.nextLine();
        Jugador encontrado = findPlayer(name);

        if (encontrado == null) {
            System.out.println("El jugador no existe");
            return;
        } else {
            System.out.println("A que partido deseas agregar puntuación?");
            int partido = scn.nextInt();

            if (partido < 0 || partido >= encontrado.getPuntosAnotados().length) {
                System.out.println("Debe elegir entre 0 y 4");
                return;
            } else {

                System.out.println("Cual es la puntuación que deseas añadir?");
                int puntos = scn.nextInt();
                if (puntos < 0) {
                    System.out.println("no puede haber puntos negativos.");
                    return;
                } else {
                    encontrado.setPuntosPartido(partido, puntos);
                    System.out.println("Se guardo la puntuación");
                }

            }
        }
    }

    private static void topscore() {
         if (jugador.isEmpty()) {
        System.out.println("No hay jugadores registrados");
        return;
    }

    Jugador maxJugador = jugador.get(0);
    int maxPuntos = maxJugador.getPuntosTotales();

    for (Jugador j : jugador) {
        if (j.getPuntosTotales() > maxPuntos) {
            maxPuntos = j.getPuntosTotales();
            maxJugador = j;
        }
    }

    System.out.println(
        "El máximo anotador es: " + maxJugador.getNombre() +
        " con " + maxPuntos + " puntos");
    }

    private static Jugador findPlayer(String name) {
        for (Jugador j : jugador) {
            if (j != null && j.getNombre().equalsIgnoreCase(name)) {
                return j;
            }
        }
        return null;
    }
}
