package piramide;
import java.util.Scanner;
public class Piramide_asteriscos {

    public static void main(String[] args) {             
        Scanner leerNumero = new Scanner(System.in);
       
        System.out.println("=========== PIRAMIDE DE ASTERISCOS ===========");
        System.out.print("¿Cuantas filas quieres (tamaño de la base)?: ");
        int numerofilas = leerNumero.nextInt();
        
        for (int i = 1; i <= numerofilas; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        leerNumero.close();
    }  
}


   
    
