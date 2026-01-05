package ciclodowhile;
import java.util.Scanner;    //Usaremos Scanner
public class Menu {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);    
      
    while(true){   //Declaramos o ponemos nuestro ciclo
       System.out.println("Bienvenido a la cafeteria");
       System.out.println("Elige tu menu favorito");
       System.out.println("Pumpkin spice latte");
       System.out.println("Latte");
       System.out.println("Americano");
       System.out.println("Capuccino");
       
       System.out.println("¿Que opcion te gustaria?");
       int opcion = scanner.nextInt();   
       //Haremos como que el cliente escoge la opcion de su pedido y eso indicara el case que se va a ejecutar
       
       switch (opcion) {
       // (opcion) es el numero que entre al Scanner. Con SWITCH hacemos los casos, recuerda romper cada caso con BREAK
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
               System.out.println("Salir");
               break;
           default:
               System.out.println("Gracias por venir");
               break;              
       }
        }
    }
}
