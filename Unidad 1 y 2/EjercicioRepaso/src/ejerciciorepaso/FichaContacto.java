package ejerciciorepaso;
import java.util.Scanner;
public class FichaContacto {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        
        System.out.println("DATOS PARA TU FICHA DE CONTACTO"); 
        System.out.println("Ingresa tu nombre:");
        String nombre=leerDatos.nextLine();        
        System.out.println("Ingresa tu edad:");
        int edad = leerDatos.nextInt();        
        System.out.println("Ingresa tu telefono:");
        String telefono = leerDatos.nextLine();        
        leerDatos.nextLine();
        System.out.println("Ingresa tus redes sociales:");
        String redes = leerDatos.nextLine();        
        System.out.println("¿Cual es tu materia favorita?");
        String materiaFav = leerDatos.nextLine();       
        leerDatos.close();
        
        System.out.println("******************************************");
        System.out.println("FICHA DE CONTACTO");
        System.out.println("Nombre: "+nombre);
        System.out.println("Edad: "+edad+" años");
        System.out.println("Telefono: "+telefono);
        System.out.println("Redes Sociales: "+redes);
        System.out.println("Materia Favorita: "+materiaFav);       
    }
}
