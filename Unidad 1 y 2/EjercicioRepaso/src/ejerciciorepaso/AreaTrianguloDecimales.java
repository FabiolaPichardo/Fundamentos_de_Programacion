package ejerciciorepaso;
import java.util.Scanner;
public class AreaTrianguloDecimales {
    public static void main(String[] args) {    
        Scanner leerMedidas = new Scanner(System.in);          
        System.out.println("AREA DE UN TRIANGULO");
 
        System.out.println("Ingresa la altura:");
        double altura = leerMedidas.nextDouble();        
        System.out.println("Ingresa la base");
        double base = leerMedidas.nextDouble();
        
        double area = base*altura;
        leerMedidas.close();
        
        System.out.println("El area es: "+area+" cm^2");
    }    
}
  