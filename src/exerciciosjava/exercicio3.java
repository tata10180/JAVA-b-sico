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
public class exercicio3 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite a letra M ou F para designar o seu sexo");
        String letraSexo = scan.next();
        
        if(letraSexo.equals("M")){
            System.out.println("Masculino");
        } else if (letraSexo.equals("F")){
            System.out.println("Feminino");
        }else {
            System.out.println("Sexo Indisponivel!");
        }
    
    }
    
}
