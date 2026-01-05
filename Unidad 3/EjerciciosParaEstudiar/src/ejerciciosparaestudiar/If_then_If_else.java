package ejerciciosparaestudiar;

import java.util.Scanner;

public class If_then_If_else {
    
    public static void main(String[] args) {
        
        Scanner leer= new Scanner(System.in);
        
        System.out.print("Nombre de alguien de la casa: ");
        String nombre= leer.next();
 
        if(nombre.equals("Ada")){
            System.out.println(nombre+" es tu mama");   
        }else if(nombre.equals("Mayu")){       
            System.out.println(nombre+" es tu hermana"); 
        }else if(nombre.equals("Lili")){
            System.out.println(nombre+" es tu hermana"); 
        }else if(nombre.equals("Memo")){
            System.out.println(nombre+" es tu papa");
        }else{
            System.out.println("Tu eres "+nombre);
        }                            
        }
    }   
