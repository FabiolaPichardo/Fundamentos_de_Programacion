package operaciones;
public class AreaCuadrado {
    public static void main(String[] args) {
        
        //CON ENTEROS
        int lado1 = 70;
        int lado2 = 70;
        int areaCuadrado= lado1*lado2;
        
        //CON DECIMALES
        double ladoA = 10.5;
        double ladoB = 10.5;
        double areaDecimales = ladoA*ladoB;
        
        //ENTEROS
        System.out.println("El area del cuadrado con enteros es "+areaCuadrado);
        //DECIMALES
        System.out.println("El area del cuadrado con decimales es "+areaDecimales);        
    }
}
