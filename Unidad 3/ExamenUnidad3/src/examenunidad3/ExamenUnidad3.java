package examenunidad3;
import java.util.Scanner;
public class ExamenUnidad3 {

    public static void main(String[] args) {
        Scanner leerUsuario = new Scanner(System.in);
        
        String sabor;
        String tamaño;
        String tipoLeche;
        double precio = 0;
        String salida;
        double total;
        double COMICIONLecheDes = 12.0;

        
        do{
        //Mostrar el menú
        System.out.println("*****************  BIENVENIDO A LA CAFETERIA  *****************");
        System.out.println("Este es el menu:");
        System.out.println("| NOMBRE DEL CAFE  |"+" CH       |"+" M        |"+" G       |");
        System.out.println("| Capuccino        |"+" $25.30   |"+" $30.0    |"+" $37.5   |");
        System.out.println("| Latte            |"+" $32.5    |"+" $38.4    |"+" $42.5   |");
        System.out.println("| Matcha           |"+" $41.5    |"+" $48.9    |"+" $52.5   |");


        //Sabor y tamaño
        System.out.println("");
        System.out.print("¿Que sabor de cafe quieres? ");
        sabor = leerUsuario.next();
        
        switch (sabor){
            case "Capuccino":
            System.out.print("¿De que tamaño lo quieres (usa la abreviacion)? ");
            tamaño = leerUsuario.next();
            if(tamaño.equals("CH")){
                precio = 25.30;                         
            }else if(tamaño.equals("M")){
                precio = 30.0;
            }else if(tamaño.equals("G")){
                precio = 37.5;
            }else{
                System.out.println("De ese no hay");
            }
            break;
            
            
            case "Latte":
            System.out.print("¿De que tamaño lo quieres (usa la abreviacion)? ");
            tamaño = leerUsuario.next();
            if(tamaño.equals("CH")){
                precio = 32.5;               
            }else if(tamaño.equals("M")){
                precio = 38.4;
            }else if(tamaño.equals("G")){
                precio = 42.5;
            }else{
                System.out.println("De ese no hay");
            }
            break;
            
            case "Matcha":
            System.out.print("¿De que tamaño lo quieres (usa la abreviacion)? ");
            tamaño = leerUsuario.next();
            if(tamaño.equals("CH")){
                precio = 41.5 ;               
            }else if(tamaño.equals("M")){
                precio = 48.9 ;
            }else if(tamaño.equals("G")){
                precio = 52.5 ;
            }else{
                System.out.println("De ese no hay");
            }
            break;
            
            default: System.out.println("De ese no hay");
        }
                
        
        //Tipo de leche
        System.out.print("¿Que leche quieres para tu cafe? Escribe Normal o Deslactosada:  " );
        tipoLeche = leerUsuario.next();
        
        if(tipoLeche.equals("Deslactosada")){
            total = precio+COMICIONLecheDes;
        }else{
            total = precio;
        }
        
        //Imprimir cuenta
        System.out.println("");
        System.out.println("******* AQUI TIENES TU CUENTA  *******");
        System.out.println("Cafe comprado: "+sabor);
        System.out.println("Tipo de leche: "+tipoLeche);
        System.out.println("TOTAL DE LA CUENTA: "+total);
       
        
        System.out.println("");
        System.out.print("¿Quieres salir? (Escribe Salir): ");
        salida = leerUsuario.next();
            
    } while (salida.equals("No"));
        
        System.out.println("");
        System.out.println("Gracias, bye");
        
        leerUsuario.close();
    }
}


//GRACIAS MAESTRA, ME GUSTA SU CLASE :)
