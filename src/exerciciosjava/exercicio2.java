/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exerciciosjava;
import java.util.Scanner;

/**
 *
 * @author thays
 */
public class exercicio2 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite um numero e descubra se e positivo ou negativo!");
        int valor = scan.nextInt();
        
        if(valor>0){
            System.out.println("O numero "+valor+" e positivo");
        }else{
            System.out.println("O numero "+valor+ " e negativo");
    }
    
 }
}
