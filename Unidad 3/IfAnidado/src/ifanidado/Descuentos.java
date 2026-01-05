package ifanidado;
public class Descuentos {
    public static void main(String[] args) {
        //Declarar variables
        boolean esMaestro = false;
        boolean esEstudiante = false;
        boolean esTerceraEdad = true;
        boolean esDiscapacitado = false;
        
        if (esEstudiante||esMaestro){
            System.out.println("TIENES DESCUENTO DEL 15%");
        }else if(esTerceraEdad){ 
            System.out.println("Tienes descuento del 20%");
        }else if (esDiscapacitado){
            System.out.println("Tienes descuento del 25%");
        }else if(esTerceraEdad && esDiscapacitado){
            System.out.println("Tienes descuento del 30%");
        }
        else{
            System.out.println("No tienes descuento");
        }   
    }
}
//El programa ejecuta a la primer condicion que encuentre verdadera
//Por eso la condicion linea16 no se cumplirá