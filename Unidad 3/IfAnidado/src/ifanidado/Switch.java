package ifanidado;
public class Switch {
    public static void main(String[] args) {
        int expresion =2;
       
        switch (expresion) {
            case 1:  //El caso debe ser del mismo tipo de dato que la variable
                System.out.println("Enero");
                break;
            case 2:
                System.out.println("Febrero");
                break;
            case 3:
            case 4:  //Aqui los 3 casos imprimen el mismo bloque de codigo
            case 5:
                System.out.println("Marzo");
            default:
                System.out.println("El mes no existe"); 
                //Cualquier otro numero imprimirá que el mes no existe
                break; //hay que cerrar los casos con "break"
        }
    }
}
