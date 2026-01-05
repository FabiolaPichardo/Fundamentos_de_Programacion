package arreglosbidimencionales;
public class ArregloNombres_Inicializacion {
    public static void main(String[] args) {
        
        String nombres[][]={
            {"Pao", "Jess", "Jesus"},
            {"Pablo", "Karla", "Isma"},
            {"Fanny", "Alex", "Samuel"}
        };
        for (int i = 0; i < nombres.length; i++) {
            for (int j = 0; j < nombres[i].length ; j++) {
         //     System.out.println(nombres[0]);    [esto imrime direcciones de memoria]
                System.out.print(nombres[i][j]+", ");
            }
            System.out.println();
        }
    }
}
//PARA ACCEDER A ESTE TIPO DE ARREGLOS SIEMPRE VAMOS A NECESITAR 2 CICLOS FOR