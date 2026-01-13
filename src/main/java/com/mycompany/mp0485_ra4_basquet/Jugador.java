/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mp0485_ra4_basquet;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author perut
 */
public class Jugador {

    private String nombre;
    private int edad;
    private int dorsal;
    private int[] puntosAnotados = new int [5];

    public Jugador(String nombre, int edad, int dorsal, int[] puntosAnotados) {
        this.dorsal = dorsal;
        this.nombre = nombre;
        this.edad = edad;
        this.puntosAnotados = puntosAnotados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public int[] getPuntosAnotados() {
        return puntosAnotados;
    }

    public void setPuntosAnotados(int[] puntosAnotados) {
        this.puntosAnotados = puntosAnotados;
    }

    public int getPuntosTotales() {
        int puntosTotales = 0;
        for (int puntosAnotado : puntosAnotados) {
            puntosTotales += puntosAnotado;

        }
        return puntosTotales;
    }
    
    public String toString() {
		return "EL jugador " + nombre + " tiene: " + edad + " años, tiene el dorsal numero: " + dorsal + " y anoto un total de: " + getPuntosTotales() + " puntos.";
    }
    public void setPuntosPartido(int partido, int puntos) {
    if (partido >= 0 && partido < puntosAnotados.length) {
        puntosAnotados[partido] = puntos;
    }
}
}
