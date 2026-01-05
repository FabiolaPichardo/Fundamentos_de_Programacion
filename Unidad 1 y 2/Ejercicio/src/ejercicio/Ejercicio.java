package ejercicio;         //1° Paquete
import java.util.Scanner;  //2° Importamos despues del paquete
public class Ejercicio {   //3° Clase pública
    public static void main(String[] args) {            //4° Método main 
        Scanner leer = new Scanner (System.in);   //Declaré Scanner como "leer"        
        System.out.println("Dime tu edad");       //Meto el sout
        int edad = leer.nextInt();                  //Declaro variable        
        leer.nextLine();  //Si quiero capturar entero y luego texto, debo limpiar mi memoria       
        System.out.println("Dime tu nombre");     //Meto el sout
        String nombre = leer.nextLine();            //Declaro variable         
        leer.close();   //Cerrar Scanner      
        System.out.println("Hola "+nombre+" tu edad es "+edad+" anios");  
    }   
}
