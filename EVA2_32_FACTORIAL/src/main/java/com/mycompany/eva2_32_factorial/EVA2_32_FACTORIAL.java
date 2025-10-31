/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_32_factorial;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA2_32_FACTORIAL {

    public static void main(String[] args) {
        Scanner captu=new Scanner(System.in);
        int valor,resu=1;
        
        System.out.println("Escriba un numero");
         valor = captu.nextInt();
         
         
          for (int i = 1; i<= valor; i++){
              resu=resu*i;
          }
          System.out.println("El resultado es :"+resu);
    }
}
