package arreglosbidimencionales;
public class ArreglosBidimencionales {

    public static void main(String[] args) {
        
        //1° FORMA 
        
        int[][] numeros = new int [4][5];  
        //SOUT(numeros); **Si lo mandas imprimir luego luego te v a dar una dirección de memoria**    
        int numero = 1;
        
        //Guardando info. en el arreglo bidimencional
        for (int i = 0; i < 4; i++) {  //Control de filas
            for (int j = 0; j < 5; j++) {   //Control de columnas
                numeros[i][j] = numero;
                numero++;
            }
        }
        //Leyendo info. en el arreglo bidimensional
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(numeros[i][j] + " ");               
            }
            System.out.println();
        }
    }
    
}
