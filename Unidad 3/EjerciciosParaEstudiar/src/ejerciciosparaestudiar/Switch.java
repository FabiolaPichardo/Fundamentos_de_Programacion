package ejerciciosparaestudiar;
import java.util.Scanner;
public class Switch {
    
    public static void main(String[] args) {
        
        Scanner leer= new Scanner(System.in);      
        int num;   //hay que declarar la variable que el Scanner se va a meter
                   //sino el while no la va a jalar
                
        do{
        System.out.print("Numero de estacion del año:");
        num = leer.nextInt();
        
        String estacion; //variable para texto
        
        switch (num){
            case 1: estacion = "Primavera";
            break;
            case 2: estacion = "Verano";
            break;
            case 3: estacion = "Otoño";
            break;
            case 4: estacion = "Invierno";
            break;
            default: estacion = "nop";
            break; 
        }
        System.out.println(estacion); 
        }while( num <=4);             
                  
    }
}
