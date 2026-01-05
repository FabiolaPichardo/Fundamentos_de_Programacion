package foorloop;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        // 5! -> 5*4*3*2*1 = ___
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dame un numero entero");
        
        int numero = scanner.nextInt();
        scanner.close();
              
        long factorial = 1; //Para obtener el factorial empezamos multiplicando por 1
               
        for (int i = 1; i <= numero; i++) {
           factorial *= i;   //1*2*3*4*5
           // *= indica que hay que hacer un incremento pero multiplicando
           
           /**factorial= 1*1 = 1    (vuelta 1)
            * incrementamos i->2
            * factorial= 1*2 = 2    (vuelta 2)
            * incrementamos i->3
            * factorial= 2*3 = 6    (vuelta 3)
            * incrementamos i->4
            * factorial= 6*4 = 24   (vuelta 4)
            * incrementamos i->5
            * factorial= 24*5 = 120 (vuelta 5) **/
        }
        System.out.println("El factorial de "+numero+" es "+factorial);
    }   
}
