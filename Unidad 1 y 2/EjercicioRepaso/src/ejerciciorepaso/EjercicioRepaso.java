package ejerciciorepaso;                               //P  paquete
import java.util.Scanner;                              //I  imortar
public class EjercicioRepaso {                         //C  clase
    public static void main(String[] args) {           //M  metodo main
        Scanner leerNumeros = new Scanner(System.in);  //eS Scanner
        
        System.out.println("SUMA DE DOS NÚMEROS");
        System.out.println("Ingresa un número");
        double n1 = leerNumeros.nextDouble();
        System.out.println("Ingresa otro numero");
        double n2 = leerNumeros.nextDouble();
        leerNumeros.close();
        double suma = n1+n2;
        
        System.out.println("La suma de estos dos numeros es "+suma);
    }  
}
