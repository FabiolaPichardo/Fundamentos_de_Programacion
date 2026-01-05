package u4.declaracion_array;
public class U4Declaracion_Array {
    public static void main(String[] args) {
       
       //Posiciones:   0 1 2 3 4 5 6 7 8 = 9
       int[]numeros = {1,2,3,4,5,6,7,8,9};   //Epacio de memoria vacios
       String[]nombres = {"Karla","Paola","Alex","Fanny","Ismael", "Evelyn","Juan Pablo",
                          "Jessi","Leonel","Jesus","Samuel","Jose A","Jose L","Uriel"};
                          // Posiciones. 14
       boolean[]banderas;
       char[]vocles;
       double[]precios;
       
       System.out.println("Longitus "+numeros.length);
       System.out.println("NUMEROS. Posicion 1: "+numeros[5]);  
       
       System.out.println("***************************************************");
       System.out.println("NOMBRES. Elemento 3 - posicion 2: "+nombres[2]);
       System.out.println("Elemento 10 - posicion 9: "+nombres[9]);
       System.out.println("Elemento 5 - posicion 4: "+nombres[4]);
       
       System.out.println("****************************************************");
        System.out.println("Direccion de memoria del arreglo =nombres=");
       System.out.println(nombres);  //Direccion de memoria       
       
       System.out.println("****************************************************");
       System.out.println("TODOS LOS NOMBRES: ");
       System.out.println("Elemento 1 - posicion 0:"+nombres[0]);
       System.out.println("Elemento 2 - posicion 1:"+nombres[1]);
       System.out.println("Elemento 3 - posicion 2:"+nombres[2]);
       System.out.println("Elemento 4 - posicion 3:"+nombres[3]);
       System.out.println("Elemento 5 - posicion 4:"+nombres[4]);
       System.out.println("Elemento 6 - posicion 5:"+nombres[5]);
       System.out.println("Elemento 7 - posicion 6:"+nombres[6]);
       System.out.println("Elemento 8 - posicion 7:"+nombres[7]);
       System.out.println("Elemento 9 - posicion 8:"+nombres[8]);
       System.out.println("Elemento 10 - posicion 9:"+nombres[9]);
       System.out.println("Elemento 11 - posicion 10:"+nombres[10]);
       System.out.println("Elemento 12 - posicion 11:"+nombres[11]);
       System.out.println("Elemento 13 - posicion 12:"+nombres[12]);
       System.out.println("Elemento 14 - posicion 13:"+nombres[13]);
          
           }       
    }   
