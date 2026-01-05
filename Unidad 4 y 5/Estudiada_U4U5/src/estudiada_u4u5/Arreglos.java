package estudiada_u4u5;
public class Arreglos {

    public static void main(String[] args) {
        
       //DECLARAR UN ARREGLO
        // tipodedato[]nombrearreglo;
        double[]decimales;
        String[]texto;
        int[]enteros;
        
        //DECLARAR E INICIALIZAR UN ARREGLO CON TAMAÑO FIJO
        //tipodato[]nombrearreglo = new tipodato[tamaño];
        double[]ndecimales = new double [5];
        
        String[]letras = new String [5];      //con este hay que consultar posicion  
        letras[0] = "All";
        letras[1] = "I";
        letras[2] = "need";
        letras[3] = "is";
        letras[4] = "one";     
        
        int[]nenteros = new int [5];
        
        //DECLARAR E INICIALIZAR CON VALORES
        //tipodato[]nombre arreglo = {valor1, valor2...valorn}
        double[]decimal = {1.1, 2.2, 3.3, 4.4, 5.5};
        String[]arrtexto = {"Space", "Enemy", "go", "fu*k",  "urself"};
        int[]entero = {1, 2, 3, 4, 5};
        
        
        //IMPRIMIR ARREGLILLOS
        System.out.println("El arreglo letras tiene "+letras.length+" posiciones");      
        System.out.println("Cancion: "+arrtexto[0]);
        System.out.println(arrtexto[0]+", tiene "+entero[4]+" letras");        
        System.out.println(arrtexto[3]+", tiene "+entero[3]+" letras");
        
        
        //ARREGLOS CON CICLO FOR     
        String[]tunder = {"one", "old", "man", "is", "enough"};
        for (int i=0; i < tunder.length; i++){
            System.out.print(tunder[i]+", ");
            
        //ARREGLOS BIDIMENCIONALES
        //tipodato[][]nombrearr= new tipodato [filas][columnas];
        
        }
    }
}  


    
   
