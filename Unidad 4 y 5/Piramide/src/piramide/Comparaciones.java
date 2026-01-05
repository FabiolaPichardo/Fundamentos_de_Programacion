package piramide;
import java.util.Scanner;
public class Comparaciones {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);      
        
        System.out.println("Dime un nombre: Ithza o Fabi");
        String nombre = leer.next();
        
        //COMPARAR STRINGS .equals("")
        if (nombre.equals("Ithza")){    
        System.out.println("Profa de Programacion");
        }
        else if (nombre.equals("Fabi")){
            System.out.println("Estudiante"); 
        }
        
        //COMPARAR NUMEROS ==
        System.out.println("Dime un numero, puede ser 1:");
        int numero = leer.nextInt();
        
        if (numero==1){
            System.out.println("efectivamente es 1");
        }
        else if (numero!=1){
            System.out.println("No es 1");
        }
    }
}   

