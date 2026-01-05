package operaciones;
public class Operaciones {
    public static void main(String[] args) {
        
        //EXCEPTION
        /**
        *int divisor = 5;
        *int dividendo = 5;   
        *int resultado = divisor/dividendo;
        *System.out.println("El resultado es "+resultado);
        * */
        
       //EJEMPLO
        /**
        * int[] numeros = {1,2,3};
        *int resultado = numeros[0]; //El cero no está dentro de los números, por eso no marca error
        *System.out.println("Resultado: "+resultado);
        * */
        
        //OPERADORES ARITMÉTICOS
        int numero1 = 20;
        int numero2 = 40;
        int suma = numero1+numero2;
        int resta = numero1-numero2;
        int multiplicacion = numero1*numero2;
        int division = numero1/numero2;
        
        System.out.println("La suma es: "+suma);
        System.out.println("La resta es: "+resta);
        System.out.println("La division es: "+division);
        System.out.println("La multiplicacion es: "+multiplicacion);
        
    }    
}
