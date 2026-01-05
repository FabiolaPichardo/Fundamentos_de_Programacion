package examenunidad3;
public class Numeros_Impares {
    public static void main(String[] args) {
        
        int divi=2, divid=2, c=0, primo=0;
        
        //Declrar arreglo
        int z[]= new int [5];
        int a=0;  //Indice
        do{
            for(divi=2; divi <= divid; divi++){
                if ((divid % divi) == 0){
                    c++;
                }
            }
            if (c<2) {
               // System.out.println("Numero primo: "+divid);
                z[a]= divid;
                a++;
                primo++;
            }
            c =0;
            divid++;
            }while (primo<5);
        
        //Ciclo para obtener los datos del arreglo       
        a=0;  //Indice en cero
        while (a<z.length)
            System.out.println("z ["+a+"] = "+z[a]);
    }
}

