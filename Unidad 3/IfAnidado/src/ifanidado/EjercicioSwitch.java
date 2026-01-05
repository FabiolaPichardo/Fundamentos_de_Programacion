package ifanidado;
public class EjercicioSwitch {
    public static void main(String[] args) {
        
        int num1 = 12;
        int num2 = 6;
        int suma = num1+num2 ;
        int resta = num1-num2;
        int multiplicacion = num1*num2;
        int valor = 2;
        
        switch (valor) {
            case 1:
                System.out.println("Suma = "+suma);
                break;
            case 2:
                System.out.println("Resta = "+resta);
                break;
            default:          
                System.out.println("Multiplicacion = "+multiplicacion);
                break;
        }
    }
}
