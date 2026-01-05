package operaciones;

public class AreaTriangulo {
    public static void main(String[] args) {
    
    //CON ENTEROS
    int base = 60;
    int altura = 80;
    int areaEnteros = base*altura/2;
    
    //CON DECIMALES
    double b = 60.80;
    double h = 80.65;
    double areaDecimales = b*h/2;
    
        System.out.println("El area con enteros es "+areaEnteros+" cm cuadrados");

        System.out.println("El area con decimales es "+areaDecimales+" cm cuadrados");
    }
 
}
