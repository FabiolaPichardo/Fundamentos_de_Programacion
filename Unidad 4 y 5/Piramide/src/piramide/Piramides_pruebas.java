package piramide;
public class Piramides_pruebas {
    public static void main(String[] args) { 

        int numero = 1;
        char letra = 'A';
        int filas = 4;

        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= i; j++) {
      System.out.println(numero+" ");
            numero++;
            }
                for (int k = 1; k < filas; k++) {
                    
            System.out.println(letra+" ");
                letra++;
                }

            }
            System.out.println();
    }
}
