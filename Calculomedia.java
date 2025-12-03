/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calculomedia;

import java.util.Scanner;

/**
 *
 * @author LAB22
 */
public class Calculomedia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
           double[] notas = new double [8] ;
           double[] mediasBimestrais = new double[4] ;
           double[] mediasSemestrais = new double[2] ;
           double mediaFinal ;
           
           // Receber as 8 notas
           System.out.println("digite as 8 notas do aluno");
           for (int i = 0; i < 8; i++) {
                   System.out.print("Nota " + (i + i) + ": ");
                   notas[i] = scanner.nextDouble ();
       
    
           }



    } 
}