package ciclodowhile;
public class CicloDoWhile {

    public static void main(String[] args) {
        int contador = 0;
        do {
            System.out.println("Paso 1 - "+contador);    
            contador ++;  
            /**Cuando yo agrego un incremento o decremento 
              al controlador es como si pusiera mi tope**/
        } while (contador < 5);
    }
}


