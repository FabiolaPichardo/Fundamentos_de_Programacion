package libreriascanner;
import java.util.Scanner;  //Indicar que usaremos la entrada de datos por el teclado
public class LibreriaScanner {
  public static void main(String[] args) {
        
    //INSTANCIA DE CLASE OBJETO:    
    Scanner scanner = new Scanner(System.in);  //Aquí Scanner se llama scanner
    
    System.out.println("Ingrese su nombre: ");
    String nombre = scanner.nextLine(); 
    /** Scanner es como Escribir 
     * next es como Leer
     * STring es el tipo de dato (de texto)*/
    System.out.println("Bienvenido "+nombre);
    
      scanner.close(); //CERRAMOS EL SCANNER
    }    
}
