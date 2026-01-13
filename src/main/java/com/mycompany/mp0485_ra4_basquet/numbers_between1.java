/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebas;

import java.util.Scanner;

/**
 *
 * @author perut
 */
public class numbers_between1 {
       public static int askForNumberBetween(int min, int max, String msg){
        Scanner sc = new Scanner (System.in);
        int opc = 0;
        boolean valido = false;
        do{
            
            System.out.println(msg);
            if(sc.hasNextInt()){
               opc = sc.nextInt();
               if(opc >= min && opc <= max){
                   valido = true;
                   
               }else{
                   System.out.println("El numero debe estar entre " + min + " y " + max);
               }
            }else{
                System.out.println("Debe introducir un numero");
                sc.next();
            }
            
        }while(!valido);
        return opc;
    }
}
