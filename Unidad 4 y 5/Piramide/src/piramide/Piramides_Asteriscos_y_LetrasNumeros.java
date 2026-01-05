package piramide;
import java.util.Scanner;
public class Piramides_Asteriscos_y_LetrasNumeros {
    
    public static void main(String[] args) {             
    Scanner leerUsuario = new Scanner(System.in);
     int opcion;

    //DECLARAR EL CICLO do while PARA QUE EL PROGRAMA SE REPITA    
    do {
    System.out.println("======== PROGRAMA DE LAS PIRAMIDES ========");
    System.out.println("Hola, este es el menu:");
    System.out.println("1. Piramide de Asteriscos");
    System.out.println("2. Piramide de Letras y Números");
    System.out.println("3. Salir");
    System.out.print("¿Que opción eliges?: ");
    opcion = leerUsuario.nextInt();
    
    
    //DECLARAR UN switch Y LOS CASOS (OPCIONES DEL MENU)
    switch (opcion) {
        case 1:
        System.out.print("¿Cuantas filas quieres para la pirámide?: ");
            int filasAsteriscos = leerUsuario.nextInt();
            imprimirPiramideAsteriscos(filasAsteriscos);
            System.out.println();
            System.out.println("Listo!");
            System.out.println();
            break;
            
        case 2:
        System.out.print("Cuantas filas quieres para la pirámide?: ");
            int filasLetrasNumeros = leerUsuario.nextInt();
            imprimirPiramideLetrasNumeros(filasLetrasNumeros);
            System.out.println();
            System.out.println("Listo!");
            System.out.println();
            break;
            
        case 3:
        System.out.println();
        System.out.println("Te vas?, Okey, bye ;) ");
        System.out.println();
            break;
            
        default:
        System.out.println("** Elige de nuevo por favor ** ");
            System.out.println();
            break;
            }
    } while (opcion != 3);
}
  
    //DEFINIOS UN METODO PARA HACER LA PIRAMIDE DE ASTERISCOS    
    public static void imprimirPiramideAsteriscos(int filas) {
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    //DEFINIOS OTRO METODO PARA HACER LA PIRAMIDE DE LETRAS Y NUMEROS
    public static void imprimirPiramideLetrasNumeros(int filas) {
        int numero = 1;
        char letra = 'A';

        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 == 0) {
                System.out.print(letra+" ");
                letra++;
                } else {
                System.out.print(numero+" ");
                numero++;
                }
            }
            System.out.println();
        }
    }
}

/**No me queda la pirámide así :/
1
AB
234
CDEF
**/