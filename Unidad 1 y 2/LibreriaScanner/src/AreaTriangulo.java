import java.util.Scanner; //Colocar "import" antes de public class para usar Sacanner  
public class AreaTriangulo {
    public static void main(String[] args) {
        
        Scanner lecturaDatos = new Scanner(System.in); //Nombramos a Scanner
        
        System.out.println("Ingrese la base");
        int base = lecturaDatos.nextInt();
        System.out.println("Ingrese la altura");
        int altura =lecturaDatos.nextInt();
        int area = base*altura/2;
        System.out.println("El area del tiruangulo es: "+area);
        
        lecturaDatos.close(); //El nombre que le des a Scanner es el que hay que usar al cerrarlo
    }
}
