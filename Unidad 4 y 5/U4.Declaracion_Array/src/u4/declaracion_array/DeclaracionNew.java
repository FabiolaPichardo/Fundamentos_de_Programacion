package u4.declaracion_array;
public class DeclaracionNew {
    public static void main(String[] args) {
        char[]vocales = new char[5];
        System.out.println(vocales);
        
        vocales[0]= 'a';
        vocales[1]= 'e';
        vocales[2]= 'i';
        vocales[3]= 'o';
        vocales[4]= 'u';
        
        System.out.println(vocales);
        System.out.println("*******************");
        
        double[]precios = new double[10];
        System.out.println(precios);
        
        precios[0]= 12.3;
        precios[1]= 14.5;
        precios[2]= 20.6;
        precios[3]= 8.5;
        precios[4]= 23.4;
        precios[5]= 34.5;
        precios[6]= 45.7;
        precios[7]= 56.2;
        precios[8]= 67.8;
        precios[9]= 89.0;
        
        System.out.println(precios);
        System.out.println("*************************************");
        
       //ARREGO DE COSAS FAVORITAS
       
       String[] cancionesFav={"Thunderclouds","Someone And Noone","Mountains", 
             "Never gonna catch me", "Devil Eyes", "Plain Jain", "Immaculate", 
             "Rondon Slag Pathy Hi", "Move your Body", "River", "Drown"};
        
       System.out.println("CANCIONES FAVORITAS: ");
       System.out.println("Cancion 1: "+cancionesFav[0]);
       System.out.println("Cancion 2: "+cancionesFav[1]);
       System.out.println("Cancion 3: "+cancionesFav[2]);
       System.out.println("Cancion 4: "+cancionesFav[3]);
       System.out.println("Cancion 5: "+cancionesFav[4]);
       System.out.println("Cancion 6: "+cancionesFav[5]);
       System.out.println("Cancion 7: "+cancionesFav[6]);
       System.out.println("Cancion 8: "+cancionesFav[7]);
       System.out.println("Cancion 9: "+cancionesFav[8]);
       System.out.println("Cancion 10: "+cancionesFav[9]);
       System.out.println("Cancion 11: "+cancionesFav[10]);
       
    }
}
