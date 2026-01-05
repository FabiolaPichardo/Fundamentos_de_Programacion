import java.util.Scanner;        //Indicamos el uso de Scanner con "import"  
public class ListaTareas {       //Sigue "public class"
     public static void main(String[] args) {     //Luego "clase main"
         
          Scanner leerTareas = new Scanner(System.in);  //Declaramos scanner
          System.out.println("LISTA DE TREAS:");
          
          System.out.println("Tarea 1:");
          String tarea1 = leerTareas.nextLine();
          
          System.out.println("Tarea 2:");
          String tarea2 = leerTareas.nextLine();
          
          System.out.println("Tarea 3:");
          String tarea3 = leerTareas.nextLine();
          
          System.out.println("Tarea 4:");
          String tarea4 = leerTareas.nextLine();
          
         leerTareas.close();   //Cerramos Scanner
     }
}
