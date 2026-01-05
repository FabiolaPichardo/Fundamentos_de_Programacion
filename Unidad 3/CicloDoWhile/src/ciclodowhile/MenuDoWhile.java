package ciclodowhile;
import java.util.Scanner;
public class MenuDoWhile {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);  
      int opcion;
              
    do{   //Ciclo
       System.out.println("Bienvenido a la cafeteria");
       System.out.println("Elige tu menu favorito");
       System.out.println("Pumpkin spice latte");
       System.out.println("Latte");
       System.out.println("Americano");
       System.out.println("Capuccino"); 
       System.out.println("¿Que opcion te gustaria?");     
       
       opcion =  scanner.nextInt();     
       //la opcion se leera hasta despues de que se muestre el menu
       switch (opcion) {   
           case 1:
            System.out.println("Elegiste un Pumpkin de $90");
            break;
           case 2:
            System.out.println("Elegiste un Latte de $50");
            break;
           case 3:
            System.out.println("Elegiste un Americano de $30");
            break;
           case 4:
            System.out.println("Elegiste un Capuccino de $70");
            break;
           case 5:
               System.out.println("Gracias por venir");
            break;
            
           default:
               System.out.println("Opcion invalida");            
       }
       }while(opcion !=5);
        }
    }



