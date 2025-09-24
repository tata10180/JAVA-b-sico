/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exerciciosjava;
import java.util.Scanner;

/**
 *
 * @author thays
 */
public class exercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite um numero: ");
        int valor1 = scan.nextInt();
        
        System.out.println("Digite o segundo numero: ");
        int valor2 = scan.nextInt();
        
        if (valor1 > valor2){
            System.out.println("O maior numero e: "+valor1);
        } else {
            System.out.println("O maior numero e: "+valor2);
        
        }
            
        // TODO code application logic here
    }
    
}
