/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package variables;

/**
 *
 * @author labcca
 */
public class Variables {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int edad; // VARIABLE: tipo dato+nombre/identificador
        String nombre= "Fabiola"; //CADENA DE TEXTO, ARREGLO
        String carrera = "TICs";
        String nombreMascota = "Doky";
        String nombreMateria = "Fundamentos de programacion";
        
        final int anioNacimiento = 2005; //CONSTANTE: final+tipo dato+identificador=valor
        final int anioActual = 2023;
         edad=anioActual-anioNacimiento;
         
        boolean apagarLuz;
        apagarLuz = false;
        System.out.println("apagarLuz"+apagarLuz); //aquí se manda imprimir el false 
        apagarLuz = true; //Si no tuvieramos el print anterior entonces el valor que se
                          //mostraria es el true por ser el ultimo que se le asigno a la variable
         
        //Imprimir (escribir)
        System.out.println("Me llamo  "+nombre+ " y estudio: "+carrera);
        //No se usan comas, se usan signos de +
        System.out.println("Mi materia favorita es "+nombreMateria+" y tengo un perro que se llama "+nombreMascota);
        System.out.println("Naci en el "+anioNacimiento+ " y tengo "+edad+" anios");
    }
    
}
