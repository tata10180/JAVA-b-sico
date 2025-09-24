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
public class exercicio4 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite uma letra e descubra se ela e vogal ou consoante!");
        String letra = scan.next();
        
        switch(letra){
            case "a" : System.out.println("vogal"); break;
            case "e" : System.out.println("vogal"); break;
            case "i" : System.out.println("vogal"); break;
            case "o" : System.out.println("vogal"); break;
            case "u" : System.out.println("vogal"); break;
            default : System.out.println("consoante");
            
        }
    }
    
}
