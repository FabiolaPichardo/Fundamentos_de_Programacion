import java.util.Scanner;     //Indicamos el uso de Scanner con "import"  
public class AreaRectangulo {
    public static void main(String[] args) {
        Scanner leerMedidas = new Scanner(System.in);   //Declaramos a Scanner
        
        System.out.println("Ingrese la base:");
        double base = leerMedidas.nextDouble();           //Dato será igual a Scanner.lectura de datos tipo Double
        System.out.println("Ingrese la altura:");     
        double altura = leerMedidas.nextDouble();         //Se leeran datos (numeros) decimales
        double area = base*altura;
        
        System.out.println("El area del rectangulo es :"+area+" cm cuadrados");
        leerMedidas.close();     //Cerramos Scanner
    }    
}
